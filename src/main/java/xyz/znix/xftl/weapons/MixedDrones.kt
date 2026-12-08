package xyz.znix.xftl.weapons

import org.jdom2.Element
import xyz.znix.xftl.BlueprintManager
import kotlin.math.ceil
import kotlin.math.roundToInt
import kotlin.random.Random

/**
 * Mixed drones: twins and triples whose copies aren't all the same drone,
 * such as two Combat Drone Is and an Anti-Ship Beam Drone I in one slot
 * (see doc/game/drone-sizes.md, Mixed drones).
 *
 * As the combined drones are (see [DroneSizes]), they're made when the
 * blueprints are loaded, as blueprints of their own (named [nameFor]), with
 * an xftlCombined element listing the drones they're made of, in the order
 * of their copies. Each copy is an instance of its own drone's blueprint
 * (see DroneBlueprint.copyBlueprint), so it works as that drone does in a
 * twin or triple of its own.
 */
object MixedDrones {
    /**
     * The groups of drones that mix: any two or three of one group, of at
     * least two kinds, in this order (so a mix's name and copies are always
     * in the same order). Copies of different groups never mix.
     */
    val GROUPS: List<List<String>> = listOf(
        // Attack
        listOf("COMBAT_1", "COMBAT_BEAM", "COMBAT_2", "COMBAT_BEAM_2", "COMBAT_FIRE"),
        // Defence
        listOf("DEFENSE_1", "ANTI_DRONE", "DRONE_SHIELD_PLAYER", "DEFENSE_2"),
        // Crew
        listOf("REPAIR", "BATTLE"),
        // Assault
        listOf("BOARDER", "BOARDER_ION"),
    )

    /** A drone needing this much power or more is of the second tier. */
    const val SECOND_TIER_POWER = 3

    /** How many times its copies' prices added up a mix costs. */
    private const val COST_FACTOR = 1.1f

    private const val PREFIX = "XFTL_MIX_"
    private const val SEPARATOR = "__"

    fun nameFor(parts: List<String>): String = PREFIX + parts.joinToString(SEPARATOR)

    fun isMixName(name: String): Boolean = name.startsWith(PREFIX)

    /** Every mix of each group: two or three of it, of at least two kinds. */
    fun allMixes(): List<List<String>> = GROUPS.flatMap { mixesOf(it) }

    private fun mixesOf(group: List<String>): List<List<String>> {
        val out = ArrayList<List<String>>()
        for (size in 2..3) {
            fun pick(from: Int, chosen: List<String>) {
                if (chosen.size == size) {
                    if (chosen.toSet().size > 1)
                        out += chosen
                    return
                }
                for (i in from until group.size)
                    pick(i, chosen + group[i])
            }
            pick(0, emptyList())
        }
        return out
    }

    /**
     * The power a mix of copies needing [powers] needs: the most any of
     * them needs, and half the rest, rounded up (the same as a twin's or
     * triple's, for copies all of one kind, see [WeaponSizes.powerFor]).
     */
    fun powerFor(powers: List<Int>): Int {
        val most = powers.max()
        return most + ceil((powers.sum() - most) / 2f).toInt()
    }

    fun costFor(costs: List<Int>): Int = (costs.sum() * COST_FACTOR).roundToInt()

    /**
     * The blueprint element of the mix of [parts]: a copy of its first
     * drone's (for its type, which the group's drones share as far as the
     * slot's concerned), with its own name, power and price, and the drones
     * it's made of. Null if a drone's missing (such as the Advanced
     * Edition's, without it).
     */
    fun mixedElement(parts: List<String>, elements: Map<String, Element>): Element? {
        val partElements = parts.map { elements[it] ?: return null }
        val elem = partElements.first().clone()
        elem.setAttribute("name", nameFor(parts))

        fun set(child: String, value: String) {
            (elem.getChild(child) ?: Element(child).also { elem.addContent(it) }).text = value
        }
        set("power", powerFor(partElements.map { it.getChildTextTrim("power").toInt() }).toString())
        set("cost", costFor(partElements.map { it.getChildTextTrim("cost")?.toInt() ?: 0 }).toString())
        // Not in the loot pool itself (see random)
        set("rarity", "0")

        val combined = Element("xftlCombined")
        combined.setAttribute("count", parts.size.toString())
        for (part in parts)
            combined.addContent(Element("drone").setAttribute("name", part))
        elem.addContent(combined)
        return elem
    }

    /** How many of [mix]'s copies are of the second tier (see [SECOND_TIER_POWER]). */
    fun secondTierCopies(mix: DroneBlueprint): Int =
        mix.copyBlueprints.count { it.power >= SECOND_TIER_POWER }

    /** Every mix that's loaded. */
    fun loaded(blueprints: BlueprintManager): List<DroneBlueprint> =
        allMixes().mapNotNull { blueprints.getOrNull(nameFor(it)) as? DroneBlueprint }

    /**
     * A mix at random, with at most [maxSecondTier] copies of the second
     * tier (see [SECOND_TIER_POWER]) and needing at most [maxPower], and
     * (if [with] is given) with that drone among its copies; null if there
     * isn't one.
     */
    fun random(
        blueprints: BlueprintManager, rand: Random, maxSecondTier: Int,
        maxPower: Int = Int.MAX_VALUE, with: String? = null
    ): DroneBlueprint? = loaded(blueprints)
        .filter { secondTierCopies(it) <= maxSecondTier && it.power <= maxPower }
        .filter { with == null || it.combinedOf.contains(with) }
        .randomOrNull(rand)

    /**
     * The chance of a drone in a store being a mix, in place of the one
     * it'd be, by how far through the game it is ([progress], 0 to 1): none
     * in the first quarter, and more and more after that. Twice as likely in
     * the hybrid sectors.
     */
    fun storeChance(progress: Float, hybridSector: Boolean): Float {
        if (progress < STORE_FROM)
            return 0f
        val chance = STORE_CHANCE_START + (STORE_CHANCE_END - STORE_CHANCE_START) * (progress - STORE_FROM) / (1f - STORE_FROM)
        return if (hybridSector) chance * 2f else chance
    }

    /**
     * How many second-tier copies a mix found by [progress] through the
     * game (0 to 1) can have: none in act 1, one in act 2, and two or three
     * in the most dangerous sectors (the Gullet and the Belly, [deadly]).
     */
    fun foundSecondTier(progress: Float, deadly: Boolean): Int = when {
        deadly -> 3
        progress < ACT_TWO_PROGRESS -> 0
        else -> 1
    }

    private const val STORE_FROM = 0.25f
    private const val STORE_CHANCE_START = 0.08f
    private const val STORE_CHANCE_END = 0.25f
    private const val ACT_TWO_PROGRESS = 0.5f

    /**
     * The chance of each of a strong enemy's drones (a long or wide ship's)
     * being a mix with it among its copies, in place of a twin or triple,
     * and of each of a boss's.
     */
    const val STRONG_ENEMY_CHANCE = 0.25f
    const val BOSS_CHANCE = 0.4f

    /** The share of an event's random combined drones that are mixes (see LootPool.getCombinedDrone). */
    const val REWARD_SHARE = 1f / 3f
}
