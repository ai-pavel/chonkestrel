package xyz.znix.xftl.weapons

import org.jdom2.Element
import xyz.znix.xftl.Animations
import xyz.znix.xftl.Blueprint
import xyz.znix.xftl.Constants
import xyz.znix.xftl.drones.*
import xyz.znix.xftl.f
import xyz.znix.xftl.game.InGameState
import xyz.znix.xftl.math.ConstPoint
import xyz.znix.xftl.math.IPoint
import xyz.znix.xftl.rendering.Colour
import xyz.znix.xftl.rendering.Image
import xyz.znix.xftl.GameText
import kotlin.math.roundToInt

class DroneBlueprint(xml: Element) : Blueprint(xml) {
    val type: DroneType = DroneType.valueOf(xml.getChildTextTrim("type"))
    override val cost: Int? = xml.getChildTextTrim("cost")?.toInt()
    val power: Int = xml.getChildTextTrim("power").toInt()
    val speed: Int? = xml.getChildTextTrim("speed")?.toInt()
    val droneImage: String? = xml.getChildTextTrim("droneImage")
    val iconImage: String? = xml.getChildTextTrim("iconImage")

    // For defence drones (which includes anti-drones)
    val cooldown: Int? = xml.getChildTextTrim("cooldown")?.toInt() // In milliseconds
    val defenceTarget: String? = xml.getChildTextTrim("target") // Either DRONES or LASERS

    // For external drones, a 0-10 chance that this drone will dodge projectiles that hit it.
    // Nothing in vanilla uses it, but it's easy to implement.
    val dodge: Int? = xml.getChildTextTrim("dodge")?.toInt()

    /**
     * The drones this one's made of, if it's a combined drone (an XFTL
     * extension, see [DroneSizes]), or empty for a normal one.
     */
    val combinedOf: List<String> =
        xml.getChild("xftlCombined")?.getChildren("drone")?.map { it.getAttributeValue("name") } ?: emptyList()

    /** How many drones this launches from its slot: its size (see doc/game/drone-sizes.md). */
    val combinedCount: Int get() = combinedOf.size.coerceAtLeast(1)

    val isCombined: Boolean get() = combinedOf.size > 1

    /**
     * Whether this is a mixed drone, a combined one whose copies aren't all
     * the same drone (see [MixedDrones]).
     */
    val isMixed: Boolean = combinedOf.toSet().size > 1

    /**
     * The name of the drone this is: its own, or for a combined one, the
     * single drone it's made of (so a twin Ion Intruder is still an Ion
     * Intruder, see BoardingDrone.isIon). A mixed drone's is its own.
     */
    val baseName: String get() = if (isMixed) name else combinedOf.firstOrNull() ?: name

    /**
     * The blueprint each of its copies is an instance of (see
     * Drones.DroneInfo.copies): this one, for each of a single or combined
     * drone's, and each of a mixed drone's its own drone's (see
     * [MixedDrones]). A mixed drone's are set as it's made (see
     * Blueprints.addMixedDrones), the rest in [finishSetup].
     */
    var copyBlueprints: List<DroneBlueprint> = emptyList()
        internal set

    /** The blueprint its copy [index] is an instance of (see [copyBlueprints]). */
    fun copyBlueprint(index: Int): DroneBlueprint = if (isMixed) copyBlueprints[index] else this

    // A combined drone is called "Twin" or "Triple", as a combined weapon is;
    // a mixed one is its drones' names, " + " between them, with a count
    // before those there are two of ("2× Combat Drone Mark I + ..."), and its
    // short name each one's token ("2×Cb1 + Bm2", see MixedDrones)
    private val plainTitle: GameText? = super.title?.let { if (isCombined) combinedName(it, "title") else it }
    private val plainShort: GameText? = super.short?.let { if (isCombined) combinedName(it, "short") else it }
    override val title: GameText? get() = if (isMixed) mixedTitle else plainTitle

    // (a mixed drone's says what it's made of, rather than being its first
    // drone's)
    private val plainDesc: GameText? = super.desc
    override val desc: GameText? get() = if (isMixed) GameText.localisedWith(MIXED_DESC, mixedTitle) else plainDesc
    override val short: GameText? get() = if (isMixed) mixedShort else plainShort

    private val mixedKinds: List<String> get() = combinedOf.distinct()
    private fun countPrefix(kind: String, spaced: Boolean): GameText? =
        combinedOf.count { it == kind }.takeIf { it > 1 }?.let { GameText.literal(if (spaced) "$it× " else "$it×") }

    private val mixedShort: GameText by lazy {
        GameText.joined(mixedKinds.map { kind ->
            val token = GameText.localised(TOKEN_PREFIX + kind)
            countPrefix(kind, false)?.let { GameText.joined(listOf(it, token)) } ?: token
        }, MIXED_SEPARATOR)
    }
    private val mixedTitle: GameText by lazy {
        GameText.joined(mixedKinds.map { kind ->
            val title = copyBlueprints.first { it.name == kind }.title ?: GameText.literal(kind)
            countPrefix(kind, true)?.let { GameText.joined(listOf(it, title)) } ?: title
        }, MIXED_SEPARATOR)
    }

    private fun combinedName(base: GameText, kind: String): GameText =
        GameText.localisedWith("xftl_weapon_${kind}_x$combinedCount", base)

    private val weaponBlueprintName: String? = xml.getChildTextTrim("weaponBlueprint")
    var weaponBlueprint: AbstractWeaponBlueprint? = null
        private set

    // The size of the icon, as it should appear in the UI. This is for roughly
    // positioning them, and obviously different drones are different sizes.
    // These are mostly guessed, I couldn't find anywhere to measure them and
    // disassembling the UI code to look for this seems a bit excessive.
    val iconSize: ConstPoint
        get() = if (isMixed) combinedIconSize(mixedSingleIconSize) else combinedIconSize(singleIconSize)

    // A mixed drone's copies' icons are drawn in spaces as big as the
    // biggest of them
    private val mixedSingleIconSize: ConstPoint
        get() = ConstPoint(copyBlueprints.maxOf { it.singleIconSize.x }, copyBlueprints.maxOf { it.singleIconSize.y })

    // A combined drone's icon is its single one's, two side by side or
    // three in a triangle (see drawIconUI)
    private fun combinedIconSize(single: ConstPoint): ConstPoint = when (combinedCount) {
        1 -> single
        2 -> ConstPoint(2 * single.x + TWIN_GAP, single.y)
        else -> ConstPoint(single.x + 2 * tripleSpread(single.x), single.y + TRIPLE_RISE)
    }

    internal val singleIconSize: ConstPoint = when (type) {
        // TODO find some logic behind this - is it the laser arm
        //  in defence drones that make them taller?
        // DEFENSE_1 drones use 46 pixels of Y in the event option UI, while COMBAT_1 uses 38.
        DroneType.DEFENSE -> ConstPoint(29, 37)
        DroneType.COMBAT -> ConstPoint(29, 29)

        // TODO fill in all the drones properly
        else -> ConstPoint(25, 25)
    }

    fun drawIconUI(game: InGameState, pos: IPoint) {
        drawIconUI(game.animations, pos, game::getImg)
    }

    // This version is used by the ship editor, since it doesn't have an InGameState instance.
    fun drawIconUI(animations: Animations, pos: IPoint, getImg: (String) -> Image) {
        if (isMixed) {
            drawMixedIcon(animations, pos, getImg)
            return
        }

        // A combined drone's is N of the single one's, as the combined
        // weapons are drawn: a twin's two side by side, a triple's three in
        // a triangle, two behind (darker, raised) and one in front
        when (combinedCount) {
            1 -> drawSingleIcon(animations, pos, getImg, Colour.white)
            2 -> {
                val offset = (singleIconSize.x + TWIN_GAP) / 2
                drawSingleIcon(animations, ConstPoint(pos.x - offset, pos.y), getImg, Colour.white)
                drawSingleIcon(animations, ConstPoint(pos.x + offset, pos.y), getImg, Colour.white)
            }

            else -> {
                val spread = tripleSpread(singleIconSize.x)
                val back = ConstPoint(0, -TRIPLE_RISE / 2)
                drawSingleIcon(animations, ConstPoint(pos.x - spread, pos.y + back.y), getImg, TRIPLE_BACK)
                drawSingleIcon(animations, ConstPoint(pos.x + spread, pos.y + back.y), getImg, TRIPLE_BACK)
                drawSingleIcon(animations, ConstPoint(pos.x, pos.y + TRIPLE_RISE / 2), getImg, Colour.white)
            }
        }
    }

    /**
     * A mixed drone's icon: as a twin's or triple's, but each copy its own
     * drone's. A triple's pair of one kind is behind, and the odd one in
     * front; with three kinds, the one needing the most power is in front.
     */
    private fun drawMixedIcon(animations: Animations, pos: IPoint, getImg: (String) -> Image) {
        val single = mixedSingleIconSize
        if (copyBlueprints.size == 2) {
            val offset = (single.x + TWIN_GAP) / 2
            copyBlueprints[0].drawSingleIcon(animations, ConstPoint(pos.x - offset, pos.y), getImg, Colour.white)
            copyBlueprints[1].drawSingleIcon(animations, ConstPoint(pos.x + offset, pos.y), getImg, Colour.white)
            return
        }
        val kinds = copyBlueprints.groupBy { it.name }
        val front = kinds.values.firstOrNull { it.size == 1 && kinds.size == 2 }?.first()
            ?: copyBlueprints.maxBy { it.power }
        val back = copyBlueprints.toMutableList().also { it.remove(front) }
        val spread = tripleSpread(single.x)
        val backY = pos.y - TRIPLE_RISE / 2
        back[0].drawSingleIcon(animations, ConstPoint(pos.x - spread, backY), getImg, TRIPLE_BACK)
        back[1].drawSingleIcon(animations, ConstPoint(pos.x + spread, backY), getImg, TRIPLE_BACK)
        front.drawSingleIcon(animations, ConstPoint(pos.x, pos.y + TRIPLE_RISE / 2), getImg, Colour.white)
    }

    private fun drawSingleIcon(animations: Animations, pos: IPoint, getImg: (String) -> Image, filter: Colour) {
        var base: Image? = null

        // For indoor drones, use their portrait.
        // For some reason, the ion intruder drone (BOARDER_ION) doesn't set
        // it's iconImage such that we can access it - likely due to it being
        // hardcoded - so leave it null to use missingImage.
        // (the Ion Intruder has its own look, if its animations are there)
        val ionLook = type == DroneType.BOARDER && baseName == BoardingDrone.ION_INTRUDER &&
                animations.animations.containsKey("${BoardingDrone.ION_LOOK}_portrait")
        val indoorIcon = when {
            type == DroneType.REPAIR -> "repair"
            ionLook -> BoardingDrone.ION_LOOK
            type == DroneType.BATTLE || type == DroneType.BOARDER -> "battle"
            else -> null
        }
        if (indoorIcon != null) {
            // Standing still, facing down: the first frame of its walk, as
            // its portrait (the first frame of its sheet) is the repair
            // drone and the Ion Intruder at work, sparks and all
            val portraitAnim = animations.animations["${indoorIcon}_walk_down"]
                ?: animations.animations["${indoorIcon}_portrait"]
            if (portraitAnim != null) {
                val img = getImg(portraitAnim.sheet.sheetPath)
                base = portraitAnim.sheet.getSprite(img, portraitAnim.x, portraitAnim.y)
            }
        }

        // Special-case the hacking drone, though obviously it's probably
        // not great if the player is seeing this outside a debug menu.
        if (name == "DRONE_HACKING") {
            base = getImg("img/ship/drones/drone_hack_base.png")
        }

        // Otherwise use the outside charged image - this won't exist
        // for indoor drones, so only use it if there isn't a portrait.
        if (base == null && droneImage != null) {
            base = getImg("img/ship/drones/${droneImage}_charged.png")
        }

        if (base == null)
            base = getImg(Constants.MISSING_FILE_PATH)

        // Be sure to pixel-align the image, to make it as sharp as possible.
        val imgX = pos.x - base.width / 2
        var imgY = pos.y - base.height / 2

        if (type == DroneType.DEFENSE) {
            // Shift everything down to account for the gun sticking out.
            imgY += 4
        }

        base.draw(imgX.f, imgY.f, filter)

        // Draw the laser for defence drones.
        // Note that while the normal defence drones have a fully-charged
        // gun sprite, the anti-drone doesn't and uses a separate gun and
        // charge glow sprite.
        if (type == DroneType.DEFENSE) {
            val gunBase = getImg("img/ship/drones/${droneImage}_gun_on.png")
            gunBase.draw(imgX.f, imgY.f, filter)

            val gunGlow = getImg("img/ship/drones/${droneImage}_gun_charged.png")
            gunGlow.draw(imgX.f, imgY.f, filter)
        }
    }

    fun makeInstance(): AbstractDrone {
        return when (type) {
            DroneType.REPAIR -> RepairDrone(this)
            DroneType.BATTLE -> AntiPersonnelDrone(this)
            DroneType.BOARDER -> BoardingDrone(this)
            DroneType.COMBAT -> CombatDrone(this)
            DroneType.DEFENSE -> DefenceDrone(this)
            DroneType.SHIP_REPAIR -> HullRepairDrone(this)
            DroneType.SHIELD -> ShieldDrone(this)
            else -> DummyDrone(this)
        }
    }

    override fun finishSetup(content: InGameState.GameContent) {
        super.finishSetup(content)

        if (weaponBlueprintName != null) {
            weaponBlueprint = content.blueprintManager[weaponBlueprintName] as AbstractWeaponBlueprint
        }

        if (isMixed)
            copyBlueprints = combinedOf.map { content.blueprintManager[it] as DroneBlueprint }
        else
            copyBlueprints = List(combinedCount) { this }
    }

    enum class DroneType(val needsHostileShip: Boolean) {
        COMBAT(true),
        SHIP_REPAIR(false),
        DEFENSE(false),
        REPAIR(false),
        BATTLE(false),
        BOARDER(true),
        HACKING(true),
        SHIELD(false),
    }

    // A fake drone that does nothing, to avoid the game crashing
    // if an unsupported drone is deployed.
    // (This is more useful with enemy ships, as otherwise
    // unsupported drones being deployed by the enemy ship would trigger
    // a for-the-player unavoidable crash, with no apparent reason).
    private class DummyDrone(type: DroneBlueprint) : AbstractDrone(type) {
        init {
            println("WARNING: Initialising dummy drone ${type.name}, actual drone isn't implemented.")
        }
    }

    companion object {
        // The combined drones' icons (see drawIconUI): the gap between a
        // twin's two, how far a triple's back two are raised above its
        // front one, how far out to the sides they are (as a share of an
        // icon's width), and how much darker they're drawn
        private const val TWIN_GAP = 2
        private const val TRIPLE_RISE = 8
        private fun tripleSpread(iconWidth: Int): Int = (iconWidth * 0.55f).roundToInt()
        private val TRIPLE_BACK = Colour(0.65f, 0.65f, 0.65f, 1f)

        // A mixed drone's short name: each of its drones' tokens (these keys
        // and the drone's name), joined by this
        const val TOKEN_PREFIX = "xftl_drone_token_"
        const val MIXED_SEPARATOR = " + "
        private const val MIXED_DESC = "xftl_drone_mixed_desc"
    }

}
