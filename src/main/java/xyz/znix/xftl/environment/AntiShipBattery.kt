package xyz.znix.xftl.environment

import org.jdom2.Element
import xyz.znix.xftl.Ship
import xyz.znix.xftl.game.FTLSound
import xyz.znix.xftl.game.InGameState
import xyz.znix.xftl.layout.Room
import xyz.znix.xftl.math.ConstPoint
import xyz.znix.xftl.random
import xyz.znix.xftl.rollChance
import xyz.znix.xftl.rendering.Graphics
import xyz.znix.xftl.rendering.Colour
import xyz.znix.xftl.savegame.ObjectRefs
import xyz.znix.xftl.savegame.RefLoader
import xyz.znix.xftl.savegame.SaveUtil
import xyz.znix.xftl.weapons.AbstractWeaponBlueprint
import xyz.znix.xftl.weapons.AbstractWeaponProjectile
import xyz.znix.xftl.weapons.MissileBlueprint
import xyz.znix.xftl.weapons.ProjectileLoadCallback
import kotlin.random.Random
import kotlin.random.nextInt

/**
 * A planet's (or the rebel fleet's) Anti-Ship Battery, from an event's
 * `<environment type="PDS" target="player"/>`: every so often, it fires a
 * shot up from below the screen at the ships it's targeting, the player's,
 * the enemy's (it's on the player's side), or everyone's.
 *
 * Vanilla's timings and damage are in its executable, not its data, so
 * these are estimates: a shot every [MIN_PERIOD] to [MAX_PERIOD] seconds,
 * of [AsbProjectile]'s damage, warned of [WARNING_TIME] seconds before.
 */
class AntiShipBattery(private val game: InGameState, val target: Target) {
    enum class Target(val xmlName: String) {
        PLAYER("player"), ENEMY("enemy"), ALL("all");

        companion object {
            fun parse(name: String?): Target =
                entries.firstOrNull { it.xmlName.equals(name, ignoreCase = true) } ?: PLAYER
        }
    }

    /** Whether it fires at the player, rather than only at the enemy. */
    val targetsPlayer: Boolean get() = target != Target.ENEMY

    // The first shot comes a little later than the rest, to give the player
    // time to get their bearings
    private var timeToShot = FIRST_SHOT_TIME

    // With target="all", it takes turns between the player and the enemy
    private var nextAtPlayer = target != Target.ENEMY

    private var hasPlayedWarning = false

    private val warningSound by lazy { game.sounds.getSample("environWarning") }

    /** True while the next shot's about to go at the player, for the 'ASB TARGET LOCKED' warning. */
    val showWarning: Boolean get() = nextAtPlayer && timeToShot < WARNING_TIME && game.player.health > 0

    fun update(dt: Float) {
        timeToShot -= dt

        if (showWarning && !hasPlayedWarning) {
            warningSound.play()
            hasPlayedWarning = true
        }

        if (timeToShot > 0f)
            return

        fire()
        timeToShot = Random.nextFloat() * (MAX_PERIOD - MIN_PERIOD) + MIN_PERIOD
        hasPlayedWarning = false
        if (target == Target.ALL)
            nextAtPlayer = !nextAtPlayer
    }

    private fun fire() {
        // Only at ships still fighting (one that's given up, or is breaking
        // up, is left alone)
        val ship: Ship = when {
            nextAtPlayer -> game.player
            else -> game.allEnemyShips.filter { !it.isDead && game.isEnemyOf(game.player, it) }.randomOrNull() ?: return
        }
        if (ship.isDead)
            return

        val shot = AsbProjectile(ship.rooms.random())

        // Up from the planet, below the ship (just inside the edge of the
        // space projectiles can be in, as an asteroid starts)
        val start = ConstPoint(Random.nextInt(-200..600), 790)

        // Whether the ship dodges it is settled as it's fired, by the ship's
        // evasion (as a weapon's shot is), so a shot that's going to miss
        // flies past the hull, through open space, rather than through the
        // ship (see AsbProjectile)
        val missed = ship.pickMissed(0, false, null)
        shot.settle(missed)
        shot.setInitialPath(start, if (missed) AsbProjectile.missPoint(ship, shot.target, start) else shot.target.pixelCentre)
        ship.projectiles.add(shot)
    }

    fun saveToXML(elem: Element) {
        val asbElem = Element("antiShipBattery")
        SaveUtil.addAttrFloat(asbElem, "timeToShot", timeToShot)
        SaveUtil.addAttrBool(asbElem, "nextAtPlayer", nextAtPlayer)
        elem.addContent(asbElem)
    }

    fun loadFromXML(elem: Element) {
        val asbElem = elem.getChild("antiShipBattery") ?: return
        timeToShot = SaveUtil.getAttrFloat(asbElem, "timeToShot")
        nextAtPlayer = SaveUtil.getAttrBool(asbElem, "nextAtPlayer")
        hasPlayedWarning = showWarning
    }

    companion object {
        // (four times as long as first thought: a shot every minute or so)
        const val FIRST_SHOT_TIME = 30f
        const val MIN_PERIOD = 55f
        const val MAX_PERIOD = 70f
        const val WARNING_TIME = 3f
    }
}

/**
 * An Anti-Ship Battery's shot (see [AntiShipBattery]): through the shields
 * and a Zoltan super shield too, always breaching the hull where it hits,
 * and shot down by defence drones, as a missile is.
 *
 * As vanilla's, it goes on through the hole it's made, up and away from
 * the planet, growing as it comes towards the screen ([EXIT_TIME],
 * [EXIT_SCALE]). One the ship dodges (decided as it's fired, see [settle])
 * flies past the hull through open space, "miss" shown where it passes.
 */
class AsbProjectile(target: Room) : AbstractWeaponProjectile(TYPE, target) {
    // Whether it's going to miss (see settle), and whether it's past the
    // ship (missed, and "miss" shown) or out through its hull, and for how
    // long
    private var plannedMiss = false
    private var passed = false

    // Whether the ship was cloaked as it was fired, and whether a cloak
    // that's come up since has had its chance to make it miss
    private var cloakedAtFire = false
    private var cloakChecked = false
    private var exiting = false
    private var exitTime = 0f

    private fun markGone() {
        dead = true
    }

    /** Settle whether the ship dodges this, as it's fired (see AntiShipBattery.fire). */
    fun settle(missed: Boolean) {
        plannedMiss = missed
        presetMissed(missed)
        cloakedAtFire = ship.isCloakActive
    }

    /**
     * A cloak that comes up while it's on its way, after it was fired,
     * gives it one more chance to miss, of the cloak's evasion (as the
     * cloak would have, had it been up as it was fired): it swerves past
     * the hull, into open space, at the last moment.
     */
    private fun checkLateCloak() {
        if (plannedMiss || exiting || cloakChecked || cloakedAtFire || !ship.isCloakActive)
            return
        cloakChecked = true
        if (!Random.rollChance(ship.cloakEvasion))
            return
        settle(true)
        cloakedAtFire = false
        setInitialPath(ConstPoint(position.x, position.y), missPoint(ship, target, ConstPoint(position.x, position.y)))
    }

    override val defaultSpeed: Int get() = 45

    // (not once it's past, or out through the hull)
    override val isMissileForDD: Boolean get() = !exiting && !passed

    // A planet's battery is far too strong for a Zoltan shield to stop
    override val piercesSuperShield: Boolean get() = true

    // It picks ships still fighting itself (see AntiShipBattery.fire), so
    // the rule that shots at a ship that's given up miss doesn't apply
    override val missDeadEnemies: Boolean get() = false

    // Its blueprint isn't in the blueprint manager (see AsteroidProjectile)
    override val serialisationType: String get() = SERIALISATION_TYPE

    private val hitHullSound: FTLSound = ship.sys.sounds.getSample("hitHull${(1..3).random()}")
    private val hitShieldSound: FTLSound = ship.sys.sounds.getSample("hitShield${(1..3).random()}")

    init {
        drawUnderShip = false
    }

    override val drawScale: Float
        get() = if (exiting) 1f + (EXIT_SCALE - 1f) * (exitTime / EXIT_TIME).coerceIn(0f, 1f) else 1f

    override fun update(dt: Float, currentSpace: Ship) {
        checkLateCloak()
        if (exiting) {
            exitTime += dt
            if (exitTime >= EXIT_TIME)
                dead = true
        }
        super.update(dt, currentSpace)
    }

    override fun reachedTarget() {
        // A dodged one flies on past, into space
        if (plannedMiss) {
            if (!passed) {
                passed = true
                ship.sys.sounds.getSample("miss").play()
                if (ship.isPlayerShip)
                    ship.sys.achievementTracker.playerDodged()
                ship.showDamageTextAt(position, "text_miss", Colour.white)
            }
            return
        }

        // One that hits goes on through the hole it's made, growing
        if (dead || exiting)
            return
        hitHull()
        exiting = true
    }

    override fun renderPreTranslated(g: Graphics) {
        // Vanilla's ASB shot, pointing right (along its direction)
        val sprite = ship.sys.animations["pds"].spriteAt(ship.sys, 0)
        val size = sprite.imageSize
        sprite.draw(ConstPoint(-size.x / 2, -size.y / 2))
    }

    override fun hitHull() {
        super.hitHull()
        hitHullSound.play()
    }

    override fun hitShields() {
        super.hitShields()
        hitShieldSound.play()
    }

    override fun saveToXML(elem: Element, refs: ObjectRefs) {
        super.saveToXML(elem, refs)
        SaveUtil.addRoomRef(elem, "target", refs, target)
        SaveUtil.addAttrBool(elem, "asbMiss", plannedMiss)
        SaveUtil.addAttrBool(elem, "asbPassed", passed || exiting)
    }

    companion object {
        const val SERIALISATION_TYPE = "antiShipBattery"

        // How long it takes to go on through the hull, and how much bigger
        // than its image it's drawn by then
        const val EXIT_TIME = 0.6f
        const val EXIT_SCALE = 3f

        // How far outside the ship's rooms a dodged shot passes
        private const val MISS_MARGIN = 70

        /**
         * Where a shot from [start] at [ship]'s [target] room that's going to
         * miss goes: beside the ship's rooms, level with the room, on the
         * side the shot's coming from, out in open space.
         */
        fun missPoint(ship: Ship, target: Room, start: ConstPoint): ConstPoint {
            val left = ship.rooms.minOf { it.offsetX }
            val right = ship.rooms.maxOf { it.offsetX + it.pixelWidth }
            val x = if (start.x < (left + right) / 2) left - MISS_MARGIN else right + MISS_MARGIN
            return ConstPoint(x, target.pixelCentre.y)
        }

        private val TYPE: AbstractWeaponBlueprint

        init {
            fun addElem(elem: Element, name: String, value: String) {
                val content = Element(name)
                content.text = value
                elem.addContent(content)
            }

            // As with AsteroidProjectile's
            val elem = Element("weaponBlueprint")
            elem.setAttribute("name", "!!INTERNAL Anti-Ship Battery")
            addElem(elem, "explosion", "explosion1")
            addElem(elem, "weaponArt", "<<ASB - NONE>>")
            addElem(elem, "damage", "2")
            // Through any shields, as a missile
            addElem(elem, "sp", "5")
            addElem(elem, "fireChance", "1")
            // (always breaching the hull, out of 10)
            addElem(elem, "breachChance", "10")

            TYPE = MissileBlueprint(elem)
        }

        fun loadFromXML(elem: Element, refs: RefLoader, callback: ProjectileLoadCallback) {
            SaveUtil.getRoomRef(elem, "target", refs) { target ->
                val projectile = AsbProjectile(target)
                projectile.loadPropertiesFromXML(elem, refs)
                projectile.plannedMiss = elem.getAttributeValue("asbMiss")?.toBoolean() ?: false
                // (one already through the hull is gone; one past the ship
                // flies on)
                val passed = elem.getAttributeValue("asbPassed")?.toBoolean() ?: false
                if (passed && !projectile.plannedMiss)
                    projectile.markGone()
                projectile.passed = passed
                callback(projectile)
            }
        }
    }
}
