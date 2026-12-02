package xyz.znix.xftl.game

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import xyz.znix.xftl.rendering.DelayedTooltip
import xyz.znix.xftl.systems.Clonebay
import xyz.znix.xftl.systems.MainSystem
import xyz.znix.xftl.systems.Medbay
import xyz.znix.xftl.testkit.InGameTest

/**
 * The tooltips name the keys the hotkeys are bound to (vanilla's "Hotkey:
 * \1", "Add Power: \1"), or leave the line out for one that isn't bound,
 * rather than showing the placeholder.
 */
class HotkeyTooltipsTest {
    private val kit = InGameTest()

    @Test
    fun aSystemsPowerKeys() {
        for (system in kit.player.systems.filterIsInstance<MainSystem>()) {
            val text = SystemButtonTooltip.textFor(kit.state, system)
            assertFalse(text, "\\1" in text)
            val id = "sys_power_" + if (system is Medbay || system is Clonebay) "medical" else system.codename
            val key = kit.state.getButtonNameForHotkey(id, null) ?: continue
            assertTrue(text, text.lines().contains(kit.state.translator["add_power"].replace("\\1", key)))
        }
    }

    @Test
    fun aWeaponsKey() {
        val weapon = kit.player.hardpoints.firstNotNullOfOrNull { it.weapon } ?: return
        val text = (weapon.weaponBarTooltip as DelayedTooltip).getText()
        assertFalse(text, "\\1" in text)
        val key = kit.state.getButtonNameForHotkey(VanillaHotkeys.WEAPON_SLOTS[0], null) ?: return
        assertTrue(text, kit.state.translator["hotkey"].replace("\\1", key) in text)
    }

    @Test
    fun everyDroneSlotHasAHotkey() {
        // One for each slot of a big ship's three drones systems
        assertTrue(VanillaHotkeys.DRONE_SLOTS.size >= 9)
        val hotkeys = HotkeyManager()
        for (id in VanillaHotkeys.DRONE_SLOTS)
            assertTrue(id, hotkeys.byID.containsKey(id))
    }
}
