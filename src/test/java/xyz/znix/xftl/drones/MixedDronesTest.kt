package xyz.znix.xftl.drones

import org.intellij.lang.annotations.Language
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import xyz.znix.xftl.BlueprintManager
import xyz.znix.xftl.Datafile
import xyz.znix.xftl.Translator
import xyz.znix.xftl.VanillaDatafile
import xyz.znix.xftl.game.ColossalBoss
import xyz.znix.xftl.modding.SlipstreamDirectoryMod
import xyz.znix.xftl.systems.Drones
import xyz.znix.xftl.testkit.InGameTest
import xyz.znix.xftl.weapons.DroneBlueprint
import xyz.znix.xftl.weapons.MixedDrones
import java.io.File

/**
 * The mixed drones (see [MixedDrones] and doc/game/drone-sizes.md): twins
 * and triples whose copies are different drones of one group, each its own
 * drone.
 */
class MixedDronesTest {
    private fun kit(): InGameTest {
        val kit = InGameTest(extraBlueprints = listOf(BLUEPRINT_XML), playerShip = "PLAYER_SHIP_MIXED_DRONES")
        kit.powerUpAll()
        return kit
    }

    private fun InGameTest.mix(vararg parts: String) =
        state.blueprintManager[MixedDrones.nameFor(parts.toList())] as DroneBlueprint

    private fun InGameTest.equip(blueprint: DroneBlueprint): Drones {
        val drones = player.droneSystems.single()
        drones.drones[0] = Drones.DroneInfo(blueprint, null)
        return drones
    }

    @Test
    fun everyMixOfEachGroup() {
        val mixes = MixedDrones.allMixes()
        // 40 attack, 22 defence, 3 crew and 3 boarding
        assertEquals(68, mixes.size)
        assertTrue(mixes.all { it.size in 2..3 && it.toSet().size > 1 })
        // never across groups
        assertTrue(mixes.all { mix -> MixedDrones.GROUPS.any { it.containsAll(mix) } })
        // and in their group's order
        for (mix in mixes) {
            val group = MixedDrones.GROUPS.first { it.containsAll(mix) }
            assertEquals(mix.sortedBy { group.indexOf(it) }, mix)
        }
    }

    @Test
    fun powerIsTheMostAndHalfTheRest() {
        assertEquals(3, MixedDrones.powerFor(listOf(2, 2)))
        assertEquals(5, MixedDrones.powerFor(listOf(2, 2, 3)))
        assertEquals(8, MixedDrones.powerFor(listOf(4, 4, 3)))
        // as a twin's or triple's, for copies all of one kind
        assertEquals(4, MixedDrones.powerFor(listOf(2, 2, 2)))
    }

    @Test
    fun aMixIsMadeOfItsDrones() {
        val kit = kit()
        val mix = kit.mix(ANTI, SHIELD)
        assertTrue(mix.isMixed)
        assertEquals(2, mix.combinedCount)
        assertEquals(listOf(ANTI, SHIELD), mix.copyBlueprints.map { it.name })
        // (2, and half of 1, rounded up)
        assertEquals(3, mix.power)
        assertEquals(((30 + 60) * 1.1f).toInt(), mix.cost)
        // and it's never found in the loot pool itself
        assertEquals(0, mix.rarity)
    }

    @Test
    fun itsShortNameIsItsDronesTokens() {
        // (in the mod's languages: the test kit's translator is empty)
        val blueprints = BlueprintManager(modded, true)
        val english = Translator(modded, "en")
        val russian = Translator(modded, "ru")
        fun short(translator: Translator, vararg parts: String) =
            translator[(blueprints[MixedDrones.nameFor(parts.toList())] as DroneBlueprint).short!!]
        assertEquals("Cb1 + Bm1", short(english, "COMBAT_1", "COMBAT_BEAM"))
        assertEquals("2×Cb1 + Bm1", short(english, "COMBAT_1", "COMBAT_1", "COMBAT_BEAM"))
        assertEquals("БД1 + Луч1", short(russian, "COMBAT_1", "COMBAT_BEAM"))
        assertEquals("ЗД1 + АД + Щит", short(russian, "DEFENSE_1", "ANTI_DRONE", "DRONE_SHIELD_PLAYER"))
    }

    @Test
    fun eachCopyIsItsOwnDrone() {
        val kit = kit()
        val drones = kit.equip(kit.mix(ANTI, ANTI, SHIELD))
        kit.player.dronesCount = 5

        assertTrue(drones.setDronePower(0, true))
        val info = drones.drones[0]!!
        assertEquals(listOf(ANTI, ANTI, SHIELD), info.liveCopies.map { it.type.name })
        assertEquals(listOf(0, 1, 2), info.liveCopies.map { it.copyIndex })
        assertTrue(info.liveCopies.all { it.copyCount == 3 })
        assertEquals(2, kit.player.dronesCount)
    }

    @Test
    fun theLostCopyComesBackAsItsOwnDrone() {
        val kit = kit()
        val drones = kit.equip(kit.mix(ANTI, SHIELD))
        kit.player.dronesCount = 5
        assertTrue(drones.setDronePower(0, true))
        val info = drones.drones[0]!!

        info.copies[1]!!.destroy()
        assertNull(info.copies[1])
        repeat(((AbstractDrone.DRONE_DESTROYED_COOLDOWN + 1f) / 0.1f).toInt()) { kit.state.updateGameState(0.1f) }
        assertNotNull(info.copies[1])
        assertEquals(SHIELD, info.copies[1]!!.type.name)
    }

    @Test
    fun theMixesTheModUsesAreThere() {
        // The starting ships' (see tools/race_ships.py), the Splicing Bays'
        // (see tools/boss_ships.py) and those the bays build
        val blueprints = BlueprintManager(modded, true)
        assertEquals(68, MixedDrones.loaded(blueprints).size)

        val used = listOf("PLAYER_SHIP_XFTL_ENGI", "PLAYER_SHIP_XFTL_ENGI_3", "PLAYER_SHIP_XFTL_MANTIS_2", "XFTL_BOSS_MAINFRAME_BAYS")
            .flatMap { blueprints.getShip(it).initialDrones }
            .filter { MixedDrones.isMixName(it) } + ColossalBoss.BAY_DRONES.filter { MixedDrones.isMixName(it) }
        assertEquals(9, used.size)
        for (name in used)
            assertTrue(name, blueprints.getOrNull(name) is DroneBlueprint)
        // (none of them is a single drone's twin any more)
        assertFalse(blueprints.getShip("PLAYER_SHIP_XFTL_ENGI").initialDrones.contains("XFTL_X2_COMBAT_1"))
    }

    companion object {
        private val modded by lazy {
            Datafile(VanillaDatafile.createWithDefaultPath(), listOf(SlipstreamDirectoryMod(File("mods/chonkestrel").toPath())))
        }

        private const val ANTI = "ANTI_DRONE"
        private const val SHIELD = "DRONE_SHIELD_PLAYER"

        // Two drones of the defence group, both shield overchargers as far
        // as the test's concerned, so they're launched without an enemy
        @Language("XML")
        private const val BLUEPRINT_XML = """
<FTL>
    <shipBlueprint name="PLAYER_SHIP_MIXED_DRONES" layout="test_ship" img="test_ship">
        <health amount="30"/>
        <maxPower amount="30"/>
        <droneSlots>2</droneSlots>
        <systemList>
            <pilot power="1" max="1" room="0"/>
            <drones power="4" max="8" room="3"/>
        </systemList>
    </shipBlueprint>

    <systemBlueprint name="drones">
        <type>drones</type>
        <startPower>4</startPower>
        <maxPower>8</maxPower>
        <cost>1</cost>
        <upgradeCost/>
    </systemBlueprint>

    <droneBlueprint name="ANTI_DRONE">
        <type>SHIELD</type>
        <power>1</power>
        <cost>30</cost>
        <rarity>1</rarity>
        <cooldown>15000</cooldown>
        <speed>5</speed>
        <droneImage>drone_shield</droneImage>
    </droneBlueprint>

    <droneBlueprint name="DRONE_SHIELD_PLAYER">
        <type>SHIELD</type>
        <power>2</power>
        <cost>60</cost>
        <rarity>1</rarity>
        <cooldown>15000</cooldown>
        <speed>5</speed>
        <droneImage>drone_shield</droneImage>
    </droneBlueprint>
</FTL>
"""
    }
}
