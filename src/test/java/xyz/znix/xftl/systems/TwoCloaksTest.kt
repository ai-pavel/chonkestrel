package xyz.znix.xftl.systems

import org.intellij.lang.annotations.Language
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import xyz.znix.xftl.testkit.InGameTest

/**
 * A ship with two cloaking systems (the Crystal and Stealth ships, see
 * Ship.cloakingSystems): one cloaks while the other cools down, but only
 * once a short shared cooldown's over (Cloaking.SHARED_COOLDOWN).
 */
class TwoCloaksTest {
    @Test
    fun theSecondCloaksOnceTheSharedCooldownsOver() {
        val kit = InGameTest(extraBlueprints = listOf(BLUEPRINT_XML), playerShip = "PLAYER_SHIP_TWO_CLOAKS")
        kit.powerUpAll()
        val (first, second) = kit.player.cloakingSystems
        assertEquals(2, kit.player.cloakingSystems.size)

        // Not both at once
        first.activateCloak()
        assertTrue(first.active)
        second.activateCloak()
        assertFalse(second.active)

        // The first's cloak ends: the second can't cloak straight away
        first.timeRemaining = 0.01f
        kit.state.updateGameState(0.05f)
        assertFalse(first.active)
        assertTrue(second.blockedByOtherCloak)
        second.activateCloak()
        assertFalse(second.active)

        // but can once the shared cooldown's over, while the first's still
        // cooling down
        var time = 0f
        while (time < Cloaking.SHARED_COOLDOWN + 0.5f) {
            kit.state.updateGameState(0.05f)
            time += 0.05f
        }
        assertFalse(second.blockedByOtherCloak)
        second.activateCloak()
        assertTrue(second.active)
    }

    companion object {
        @Language("XML")
        private const val BLUEPRINT_XML = """
<FTL>
    <systemBlueprint name="cloaking">
        <type>cloaking</type>
        <startPower>1</startPower>
        <maxPower>3</maxPower>
        <cost>1</cost>
        <upgradeCost/>
    </systemBlueprint>
    <shipBlueprint name="PLAYER_SHIP_TWO_CLOAKS" layout="test_ship" img="test_ship">
        <health amount="30"/>
        <maxPower amount="30"/>
        <systemList>
            <pilot power="1" max="1" room="1"/>
            <cloaking power="3" max="3" room="2"/>
            <cloaking power="3" max="3" room="3"/>
        </systemList>
    </shipBlueprint>
</FTL>
"""
    }
}
