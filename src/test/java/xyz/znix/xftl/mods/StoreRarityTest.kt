package xyz.znix.xftl.mods

import org.junit.Assert.assertEquals
import org.junit.Test
import xyz.znix.xftl.BlueprintManager
import xyz.znix.xftl.Datafile
import xyz.znix.xftl.VanillaDatafile
import xyz.znix.xftl.game.LootPool
import xyz.znix.xftl.modding.SlipstreamDirectoryMod
import xyz.znix.xftl.weapons.AbstractWeaponBlueprint
import xyz.znix.xftl.weapons.DroneBlueprint
import java.io.File
import kotlin.random.Random

/**
 * The stores that favour the rarer things (the nebula and hazardous
 * sectors', see StoreProfile.rareBias) pick from the mod's whole pool of
 * weapons and drones: each one's random key is drawn once, so sorting by it
 * never fails ("Comparison method violates its general contract!", which
 * it did when the key was drawn again at every comparison).
 */
class StoreRarityTest {
    @Test
    fun theRarerThingsArePickedWithoutFailing() {
        val modded = Datafile(VanillaDatafile.createWithDefaultPath(), listOf(SlipstreamDirectoryMod(File("mods/chonkestrel").toPath())))
        val loot = LootPool(BlueprintManager(modded, true), null)
        val rand = Random(1)
        repeat(500) {
            val weapons = loot.getManyRandom(AbstractWeaponBlueprint::class.java, rand, 6, rareBias = true)
            assertEquals(6, weapons.size)
            assertEquals(6, weapons.distinctBy { it.name }.size)
            loot.getManyRandom(DroneBlueprint::class.java, rand, 6, rareBias = true)
        }
    }
}
