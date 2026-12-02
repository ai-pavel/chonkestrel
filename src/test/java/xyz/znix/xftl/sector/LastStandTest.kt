package xyz.znix.xftl.sector

import org.intellij.lang.annotations.Language
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import xyz.znix.xftl.testkit.InGameTest

/**
 * The last stand's map: where its own boss holds the base (the Mainframe,
 * see doc/game/mainframe.md) the base is in the last column, so the player
 * crosses the whole sector; and each beacon's picture over its background
 * for its column (SectorType.columnBackdrop), the hangar growing towards it.
 */
class LastStandTest {
    private fun lastStand(withBoss: Boolean): Pair<InGameTest, GameMap.SectorInfo> {
        val kit = InGameTest(sectorData = sectorData(withBoss), extraEvents = listOf(EVENT_XML))
        val map = kit.state.gameMap
        val final = map.sectors.last().single()
        assertEquals("FINAL", final.type.name)
        return kit to map.SectorInfo(final.columnNumber, 0, final.type, final.sectorClass)
    }

    @Test
    fun itsOwnBossIsInTheLastColumn() {
        val (kit, info) = lastStand(true)
        repeat(200) {
            val sector = kit.state.gameMap.generateSector(info, kit.state)
            assertTrue(sector.isLastStand)
            assertEquals(Sector.GRID_SIZE.x - 1, sector.finishBeacon.gridPos.x)
            assertNotNull(sector.findShortestPath(sector.startBeacon, sector.finishBeacon))
        }
    }

    @Test
    fun vanillasBaseIsStillInTheMiddle() {
        val (kit, info) = lastStand(false)
        repeat(50) {
            val sector = kit.state.gameMap.generateSector(info, kit.state)
            assertTrue(sector.finishBeacon.gridPos.x < Sector.GRID_SIZE.x - 1)
        }
    }

    @Test
    fun eachBeaconHasItsColumnsPicture() {
        val (kit, info) = lastStand(true)
        val sector = kit.state.gameMap.generateSector(info, kit.state)
        for (beacon in sector.beacons) {
            val path = beacon.getEnvironment(kit.state).columnBackdrop
            val match = Regex("img/stars/test_hangar_(\\d+)_(\\d+)\\.png").matchEntire(path!!)
            assertNotNull(path, match)
            assertEquals(beacon.gridPos.x, match!!.groupValues[1].toInt())
            assertTrue(match.groupValues[2].toInt() in 0 until 2)
        }

        // and nothing else in it: it's indoors
        for (beacon in sector.beacons) {
            assertEquals(listOf(Beacon.EnvironmentType.NORMAL), beacon.environmentTypes)
            assertFalse(beacon.isNebula)
        }

        // Not in an ordinary sector
        val first = kit.state.gameMap.sectors.first().single()
        val plain = kit.state.gameMap.generateSector(first, kit.state)
        assertNull(plain.beacons.first().getEnvironment(kit.state).columnBackdrop)
    }

    companion object {
        @Language("XML")
        private fun sectorData(withBoss: Boolean) = """
<FTL>
    <sectorDescription name="CIVILIAN_SECTOR" minSector="0" unique="false">
        <nameList><name>Plain</name></nameList>
        <trackList/>
        <event name="PLAIN" min="8" max="8"/>
    </sectorDescription>
    <sectorDescription name="FINAL" minSector="0" unique="false"
            ${if (withBoss) "xftlColumnBackdrop=\"img/stars/test_hangar\" xftlColumnBackdropVariants=\"2\" xftlIndoors=\"true\"" else ""}>
        <nameList><name>Last stand</name></nameList>
        <trackList/>
        ${if (withBoss) "<xftlFinishEvent>TEST_BOSS</xftlFinishEvent>" else ""}
        <event name="PLAIN" min="8" max="8"/>
        <event name="IN_NEBULA" min="6" max="6"/>
        <event name="ASTEROIDS" min="4" max="4"/>
    </sectorDescription>
    ${listOf("CIVILIAN", "HOSTILE", "NEBULA").joinToString("\n") { """
    <sectorType name="$it">
        <sector>CIVILIAN_SECTOR</sector>
    </sectorType>""" }}
</FTL>
"""

        @Language("XML")
        private const val EVENT_XML = """
<FTL>
    <event name="PLAIN"/>
    <event name="IN_NEBULA"><environment type="nebula"/></event>
    <event name="ASTEROIDS"><environment type="asteroid"/></event>
    <event name="TEST_BOSS"/>
    <event name="LAST_STAND_START"/>
    <event name="FEDERATION_BASE"/>
</FTL>
"""
    }
}
