package xyz.znix.xftl.game

import org.intellij.lang.annotations.Language
import org.junit.Assert.assertSame
import org.junit.Test
import xyz.znix.xftl.sector.Event
import xyz.znix.xftl.testkit.InGameTest

/**
 * An event shown in another's place once a game-wide counter's reached a
 * value (`<xftlInstead>`, see Event.instead and InGameState.insteadOf).
 */
class EventInsteadTest {
    private val kit = InGameTest(extraEvents = listOf(EVENTS_XML))
    private val events get() = kit.state.eventManager

    @Test
    fun itsShownOnceTheCountersThere() {
        val relay = events["TEST_RELAY"] as Event
        val silent = events["TEST_RELAY_SILENT"] as Event

        assertSame(relay, kit.state.insteadOf(relay))
        kit.state.addToCounter("TEST_CODES", 1)
        assertSame(relay, kit.state.insteadOf(relay))
        kit.state.addToCounter("TEST_CODES", 1)
        assertSame(silent, kit.state.insteadOf(relay))
        kit.state.addToCounter("TEST_CODES", 1)
        assertSame(silent, kit.state.insteadOf(relay))
    }

    @Test
    fun eventsPointingAtEachOtherDontHang() {
        kit.state.addToCounter("TEST_CODES", 5)
        kit.state.insteadOf(events["TEST_LOOP_A"] as Event)
    }

    companion object {
        @Language("XML")
        private const val EVENTS_XML = """
<FTL>
    <event name="TEST_RELAY">
        <text>A relay.</text>
        <xftlInstead counter="TEST_CODES" atLeast="2" event="TEST_RELAY_SILENT"/>
    </event>
    <event name="TEST_RELAY_SILENT">
        <text>Nothing more here.</text>
    </event>
    <event name="TEST_LOOP_A">
        <text>A.</text>
        <xftlInstead counter="TEST_CODES" atLeast="1" event="TEST_LOOP_B"/>
    </event>
    <event name="TEST_LOOP_B">
        <text>B.</text>
        <xftlInstead counter="TEST_CODES" atLeast="1" event="TEST_LOOP_A"/>
    </event>
</FTL>
"""
    }
}
