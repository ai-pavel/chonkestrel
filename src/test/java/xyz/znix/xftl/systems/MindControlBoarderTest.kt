package xyz.znix.xftl.systems

import org.intellij.lang.annotations.Language
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import xyz.znix.xftl.crew.AbstractCrew
import xyz.znix.xftl.game.Difficulty
import xyz.znix.xftl.testkit.InGameTest
import xyz.znix.xftl.testkit.addCrew

/**
 * A boarder the player mind controls turns on the others who came with
 * them, before anything else, rather than going off to repair or man the
 * player's systems. And mind controlling a room where one of the player's
 * own crew is under the enemy's mind control frees them first.
 */
class MindControlBoarderTest {
    private fun createKit(enemy: String = "TEST_BOARDED_BY"): InGameTest {
        val kit = InGameTest(extraBlueprints = listOf(BLUEPRINT_XML), extraEvents = listOf(EVENT_XML),
            playerShip = "PLAYER_SHIP_MIND_BOARDER_TEST")
        kit.state.debugSpawnShip(kit.state.eventManager.getShip(enemy), Difficulty.NORMAL, 0, 1)
        kit.powerUpAll()
        return kit
    }

    @Test
    fun testTheControlledBoarderFightsTheOthersInTheRoom() {
        val kit = createKit()
        val enemy = kit.state.enemy!!
        // (the test ship's big room, as the others take one each)
        val room = kit.player.rooms[5]
        val boarders = List(2) {
            kit.addCrew(kit.player, room, AbstractCrew.SlotType.INTRUDER, owner = enemy)
        }
        repeat(2) { kit.state.updateGameState(0.01f) }

        val mind = kit.player.mindControl!!
        mind.selectRoom(room)
        val controlled = mind.controlledCrew!!
        val other = boarders.single { it != controlled }

        repeat(40) { kit.state.updateGameState(0.1f) }

        assertEquals(mind, controlled.mindControlledBy)
        assertTrue("the other boarder is hurt", other.health < other.maxHealth)
    }

    @Test
    fun testTheControlledBoarderFightsBeforeRepairingTheShields() {
        // As in a game: the boarders broke the shields, and the one
        // controlled went to repair them, leaving the others alone
        val kit = createKit()
        val controlledRoom = kit.player.rooms[0]
        val othersRoom = kit.player.rooms[5]
        // (boarders whose ship is gone, as the Lanius were)
        val target = kit.addCrew(kit.player, controlledRoom, AbstractCrew.SlotType.INTRUDER)
        val other = kit.addCrew(kit.player, othersRoom, AbstractCrew.SlotType.INTRUDER)
        repeat(2) { kit.state.updateGameState(0.01f) }

        val mind = kit.player.mindControl!!
        mind.selectRoom(controlledRoom)
        assertEquals(target, mind.controlledCrew)
        kit.player.shields!!.dealDamage(2, 0)

        repeat(30) { kit.state.updateGameState(0.1f) }

        assertEquals(mind, target.mindControlledBy)
        assertNotEquals("the controlled boarder isn't at the shields", kit.player.shields!!.room, target.room)
        assertTrue("the other boarder is hurt", other.health < other.maxHealth)
    }

    @Test
    fun testFreeingOurOwnCrewComesFirst() {
        // (the boarders are picked at random otherwise, so several times)
        repeat(10) {
            val kit = createKit("TEST_MIND_ENEMY")
            val enemy = kit.state.enemy!!
            val room = kit.player.rooms[5]
            repeat(3) { kit.addCrew(kit.player, room, AbstractCrew.SlotType.INTRUDER, owner = enemy) }
            val ours = kit.addCrew(kit.player, room)

            // The enemy's mind control has one of the player's crew
            val theirs = enemy.mindControl!!
            enemy.purchasedReactorPower = 10
            enemy.updateAvailablePower()
            theirs.increasePower()
            theirs.debugControl(ours)
            kit.state.updateGameState(0.01f)
            assertEquals(theirs, ours.mindControlledBy)

            // The player's frees them, rather than taking a boarder
            val mind = kit.player.mindControl!!
            mind.selectRoom(room)
            kit.state.updateGameState(0.01f)
            assertEquals(null, ours.mindControlledBy)
            assertEquals(null, mind.controlledCrew)
        }
    }

    companion object {
        @Language("XML")
        private const val BLUEPRINT_XML = """
<FTL>
    <systemBlueprint name="mind">
        <type>mind</type>
        <startPower>1</startPower>
        <maxPower>3</maxPower>
        <cost>1</cost>
        <upgradeCost/>
    </systemBlueprint>
    <systemBlueprint name="shields">
        <type>shields</type>
        <startPower>2</startPower>
        <maxPower>8</maxPower>
        <cost>1</cost>
        <upgradeCost/>
    </systemBlueprint>

    <shipBlueprint name="PLAYER_SHIP_MIND_BOARDER_TEST" layout="test_ship" img="test_ship">
        <health amount="30"/>
        <maxPower amount="30"/>
        <systemList>
            <pilot power="1" max="1" room="1"/>
            <mind power="1" max="3" room="2"/>
            <shields power="2" max="8" room="3"/>
        </systemList>
    </shipBlueprint>

    <shipBlueprint name="TEST_BOARDED_BY_SHIP" layout="test_ship" img="test_ship">
        <health amount="30"/>
        <maxPower amount="30"/>
        <systemList>
            <pilot power="1" max="1" room="1"/>
        </systemList>
    </shipBlueprint>

    <shipBlueprint name="TEST_MIND_ENEMY_SHIP" layout="test_ship" img="test_ship">
        <health amount="30"/>
        <maxPower amount="30"/>
        <systemList>
            <pilot power="1" max="1" room="1"/>
            <mind power="1" max="3" room="2"/>
        </systemList>
    </shipBlueprint>
</FTL>
"""

        @Language("XML")
        private const val EVENT_XML = """
<FTL>
    <ship name="TEST_BOARDED_BY" blueprint="TEST_BOARDED_BY_SHIP"/>
    <ship name="TEST_MIND_ENEMY" blueprint="TEST_MIND_ENEMY_SHIP"/>
</FTL>
"""
    }
}
