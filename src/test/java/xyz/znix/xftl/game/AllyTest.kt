package xyz.znix.xftl.game

import org.intellij.lang.annotations.Language
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import xyz.znix.xftl.testkit.InGameTest

/**
 * Ships fighting on the player's side (see Opponent.ally): an enemy wingman
 * the player's bribed, and a mercenary hired for the next fight. They fight
 * the player's enemies, who fight them back, give no rewards, and leave once
 * the fight's over.
 */
class AllyTest {
    // (the enemy crewed by default: an automated ship has nobody aboard to
    // take a bribe)
    private fun createKit(
        playerShip: String = "PLAYER_SHIP_THREE_ENEMIES", update: Boolean = true, enemy: String = "TEST_PLAIN_ENEMY"
    ): InGameTest {
        val kit = InGameTest(
            extraBlueprints = listOf(WingmanTest.BLUEPRINT_XML),
            extraEvents = listOf(WingmanTest.EVENT_XML, TURNCOAT_XML),
            playerShip = playerShip
        )
        if (update) {
            kit.state.debugSpawnShip(kit.state.eventManager.getShip(enemy), Difficulty.NORMAL, 0, 1)
            kit.state.updateGameState(0.01f)
        }
        return kit
    }

    // The first wingman, hurt, offers to turn, and the player takes it
    private fun bribeWingman(kit: InGameTest): Opponent {
        val wingman = kit.state.wingmen.first()
        wingman.ship.health = wingman.ship.maxHealth / 2
        kit.state.offerTurncoat(wingman, true)
        assertTrue(kit.state.isTurncoatOffered)
        kit.state.turncoatAccepted()
        return wingman
    }

    @Test
    fun aBribedWingmanFightsForThePlayer() {
        val kit = createKit()
        val main = kit.state.enemy!!
        val wingman = bribeWingman(kit)
        val ally = wingman.ship

        assertTrue(wingman.ally)
        assertFalse(wingman.hostile)
        assertTrue(kit.state.isAlly(ally))
        // It's not the player's enemy, and fights the player's
        assertFalse(kit.state.isEnemyOf(kit.player, ally))
        assertTrue(kit.state.isEnemyOf(ally, main))
        assertTrue(kit.state.isEnemyOf(main, ally))
        assertSame(main, kit.state.getEnemyOf(ally))
        // The enemy fights the player and its ally
        assertTrue(ally in kit.state.getOpponentShips(main))
        assertTrue(kit.player in kit.state.getOpponentShips(main))
        // Shots at it count
        assertFalse(ally.isAtPeace)

        // Its AI goes for the player's enemy
        kit.state.updateGameState(0.1f)
        assertSame(main, wingman.ai.player)
    }

    @Test
    fun thePlayersShotsAtATurncoatMissAndItsOldLeadersHit() {
        val kit = createKit()
        val main = kit.state.enemy!!
        // Before it turns, the player's shots are in the fight with it
        val wingman = kit.state.wingmen.first()
        assertFalse(wingman.ship.isOutOfTheFightWith(kit.player))

        val ally = bribeWingman(kit).ship
        // The player's shots still on their way to it miss
        assertTrue(ally.isOutOfTheFightWith(kit.player))
        assertTrue(ally.pickMissed(shooter = kit.player))
        // its old leader's still hit it
        assertFalse(ally.isOutOfTheFightWith(main))
        // and its own shots at the player, fired before it turned, miss
        assertTrue(kit.player.isOutOfTheFightWith(ally))
        // while the enemy's still hit the player
        assertFalse(kit.player.isOutOfTheFightWith(main))
    }

    @Test
    fun onlyAHurtWingmanOffersToTurnOnceAFight() {
        val kit = createKit()
        val main = kit.state.mainOpponent!!
        val wingman = kit.state.wingmen.first()
        // (forget an offer as the fight started, which a wingman makes now
        // and then, see anUnhurtWingmanMayOfferAsTheFightStarts)
        kit.state.eventDialogueClosed()

        // Not the main enemy ship
        assertFalse(kit.state.canTurncoat(main))
        assertTrue(kit.state.canTurncoat(wingman))

        // Not before it's hurt
        kit.state.offerTurncoat(wingman, true)
        assertFalse(kit.state.isTurncoatOffered)

        // Hurt, it has its chance once: if it doesn't offer then, it won't
        wingman.ship.health = wingman.ship.maxHealth / 2
        kit.state.offerTurncoat(wingman, false)
        assertFalse(kit.state.isTurncoatOffered)
        kit.state.offerTurncoat(wingman, true)
        assertFalse(kit.state.isTurncoatOffered)
        assertTrue(wingman.hostile)

        // An offer not taken is forgotten when the window closes
        val other = kit.state.wingmen.last()
        other.ship.health = other.ship.maxHealth / 2
        kit.state.offerTurncoat(other, true)
        assertTrue(kit.state.isTurncoatOffered)
        kit.state.eventDialogueClosed()
        kit.state.turncoatAccepted()
        assertTrue(other.hostile)
    }

    @Test
    fun anAutomatedWingmanNeverOffersToTurn() {
        // A drone ship has nobody aboard to take the money
        val kit = createKit(enemy = "TEST_ENEMY")
        kit.state.eventDialogueClosed()
        val wingman = kit.state.wingmen.first()
        assertTrue(wingman.ship.isAutoScout)
        assertFalse(kit.state.canTurncoat(wingman))

        wingman.ship.health = wingman.ship.maxHealth / 2
        kit.state.offerTurncoat(wingman, true)
        assertFalse(kit.state.isTurncoatOffered)
        wingman.earlyTurncoatRolled = false
        assertFalse(kit.state.offerEarlyTurncoat(wingman, true))
    }

    @Test
    fun anUnhurtWingmanMayOfferAsTheFightStarts() {
        val kit = createKit()
        val first = kit.state.wingmen.first()
        val second = kit.state.wingmen.last()
        // (the fight's first update gave them their chance already: again)
        first.earlyTurncoatRolled = false
        second.earlyTurncoatRolled = false

        // Unhurt, it offers, and takes the offer
        assertEquals(first.ship.maxHealth, first.ship.health)
        assertTrue(kit.state.offerEarlyTurncoat(first, true))
        assertTrue(kit.state.isTurncoatOffered)
        // Only one at the start of a fight
        assertFalse(kit.state.offerEarlyTurncoat(second, true))
        kit.state.turncoatAccepted()
        assertTrue(first.ally)
    }

    @Test
    fun someKindsAreMoreWillingThanOthers() {
        fun willingness(spec: String): Float {
            val kit = createKit(update = false)
            kit.state.debugSpawnShip(kit.state.eventManager.getShip(spec), Difficulty.NORMAL, 0, 1)
            return kit.state.turncoatWillingness(kit.state.enemy!!)
        }
        val plain = willingness("TEST_ENEMY")
        assertEquals(1f, plain)
        assertTrue(willingness("TEST_PIRATE_ENEMY") > plain)
        assertTrue(willingness("TEST_REBEL_ENEMY") < plain)
        // Nobody the Chorus holds
        assertEquals(0f, willingness("TEST_JOINED_ENEMY"))
    }

    @Test
    fun someKindsSurrenderSoonerThanOthers() {
        fun surrender(spec: String): Float {
            val kit = createKit(update = false)
            kit.state.debugSpawnShip(kit.state.eventManager.getShip(spec), Difficulty.NORMAL, 0, 1)
            return kit.state.surrenderWillingness(kit.state.enemy!!)
        }
        assertEquals(1f, surrender("TEST_PLAIN_ENEMY"))
        // (and an automated ship, with nobody aboard to give up, never)
        assertEquals(0f, surrender("TEST_ENEMY"))
        assertTrue(surrender("TEST_PIRATE_ENEMY") > 1f)
        assertTrue(surrender("TEST_REBEL_ENEMY") < 1f)
        assertEquals(0f, surrender("TEST_JOINED_ENEMY"))
    }

    @Test
    fun alliesLeaveOnceTheFightsOver() {
        val kit = createKit()
        val ally = bribeWingman(kit).ship

        // Every other ship's gone: the ally jumps away
        for (opponent in kit.state.opponents.filter { !it.ally })
            opponent.ship.health = 0
        repeat(100) { kit.state.updateGameState(0.1f) }
        assertFalse(kit.state.isShipPresent(ally))
        assertTrue(kit.state.opponents.none { it.ally })
    }

    @Test
    fun anAllyIsSaved() {
        val kit = createKit()
        val ally = bribeWingman(kit).ship
        val slot = kit.state.getEnemySlot(ally)

        val loaded = InGameState(null, kit.state.content, kit.state.saveGameState())
        val loadedAlly = loaded.opponents[slot]
        assertTrue(loadedAlly.ally)
        assertFalse(loadedAlly.hostile)
    }

    @Test
    fun aHiredMercenaryJoinsTheNextFight() {
        val kit = createKit(update = false)
        kit.state.hireMercenary("TEST_ENEMY")
        assertEquals("TEST_ENEMY", kit.state.pendingMercenary)

        // (and it's saved until then)
        val saved = InGameState(null, kit.state.content, kit.state.saveGameState())
        assertEquals("TEST_ENEMY", saved.pendingMercenary)

        kit.state.debugSpawnShip(kit.state.eventManager.getShip("TEST_ENEMY"), Difficulty.NORMAL, 0, 1)
        kit.state.updateGameState(0.01f)
        val allies = kit.state.opponents.filter { it.ally }
        assertEquals(1, allies.size)
        assertNull(kit.state.pendingMercenary)
        // It took a window, rather than there being four
        assertTrue(kit.state.opponents.size <= Opponent.MAX_ENEMY_SHIPS)
        // and it's never the main ship
        assertFalse(kit.state.mainOpponent!!.ally)

        // It's marked as hired, unlike a bribed wingman, so it takes its
        // cut of the rewards while it's still fighting, and that's saved
        assertTrue(allies.single().mercenary)
        assertTrue(kit.state.isMercenaryFighting)
        val midFight = InGameState(null, kit.state.content, kit.state.saveGameState())
        assertTrue(midFight.isMercenaryFighting)
    }

    @Test
    fun aMercenaryTakesHalfTheResources() {
        val total = ResourceSet()
        total.scrap = 31
        total.fuel = 3
        total.missiles = 2
        total.droneParts = 0
        val cut = FleetRewards.mercenaryCut(total)
        // Half of each, rounded down for it, so an odd one's the player's
        assertEquals(15, cut.scrap)
        assertEquals(1, cut.fuel)
        assertEquals(1, cut.missiles)
        assertEquals(0, cut.droneParts)
        assertEquals(16, total.scrap)
        assertEquals(2, total.fuel)
        assertEquals(1, total.missiles)
    }

    companion object {
        // The offer, as the mod's (see events.xml.append), for each part of the game
        @Language("XML")
        private const val TURNCOAT_XML = """
<FTL>
    <event name="XFTL_TURNCOAT">
        <text>Pay us and we'll turn.</text>
        <choice><text>Pay.</text><event><text>Done.</text><xftlTurncoat/></event></choice>
        <choice><text>Refuse.</text><event/></choice>
    </event>
    <event name="XFTL_TURNCOAT_EARLY" load="XFTL_TURNCOAT"/>
    <!-- (crewed: an automated ship never surrenders) -->
    <ship name="TEST_PLAIN_ENEMY" auto_blueprint="TEST_CREWED_ENEMY_SHIP"/>
    <ship name="TEST_PIRATE_ENEMY" auto_blueprint="TEST_CREWED_ENEMY_SHIP"/>
    <ship name="TEST_REBEL_ENEMY" auto_blueprint="TEST_CREWED_ENEMY_SHIP"/>
    <ship name="TEST_JOINED_ENEMY" auto_blueprint="TEST_CREWED_ENEMY_SHIP"/>
</FTL>
"""
    }
}
