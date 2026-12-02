package xyz.znix.xftl.devutil

import xyz.znix.xftl.XftlDebug
import xyz.znix.xftl.game.InGameState
import xyz.znix.xftl.game.MainGame
import xyz.znix.xftl.sector.EventList
import xyz.znix.xftl.sector.IEvent
import xyz.znix.xftl.sys.GameContainer
import xyz.znix.xftl.sys.LWJGLGameContainer
import kotlin.random.Random

/**
 * The events viewer (XFTL_EVENTS_DEMO, or `make strange` and `make
 * unhinged`, see doc/game/events.md): a new game, at a beacon with no
 * ship, that plays an event list's events one after another, in the list's
 * order, to read them and try their choices in the game itself.
 *
 * Every blue option is open (see DialogueWindow.checkReq), whatever the
 * ship and crew are, and the ship has plenty of scrap, fuel, missiles and
 * drone parts, so every choice can be picked. Once an event's done (its
 * windows closed, and any fight it started won, or ended), the next one
 * comes; after the last, the first again. The top right corner (in place
 * of debug mode's sector, see [status]) and the terminal say which it is,
 * and how many of the list's have been seen so far.
 */
class EventsDemo(private val main: MainGame, private val listName: String) {
    private var started = false
    private var events: List<IEvent> = emptyList()
    private var next = 0
    // The ones seen so far, by their place in the list
    private val seen = HashSet<Int>()

    // When the last event was done, so the next waits a moment
    private var doneSince = 0L

    // (the window's size, which LWJGLGameContainer.afterRender passes, isn't needed)
    @Suppress("UNUSED_PARAMETER")
    fun afterRender(width: Int, height: Int) {
        val game = main.currentState as? InGameState ?: return
        if (!started) {
            started = true
            start(game)
            return
        }
        if (events.isEmpty())
            return

        val busy = game.shipUI.isWindowOpen || game.opponents.any { it.hostile }
        val now = System.nanoTime()
        if (busy) {
            doneSince = 0L
            return
        }
        if (doneSince == 0L) {
            doneSince = now
            return
        }
        if (now - doneSince < PAUSE_SECONDS * 1e9)
            return
        doneSince = 0L
        show(game)
    }

    private fun start(game: InGameState) {
        val list = game.eventManager.getOrNull(listName) as? EventList
        if (list == null) {
            println("[events] No event list $listName")
            return
        }
        events = flatten(list)
        println("[events] ${events.size} events in $listName, every blue option open")

        // Plenty of everything, so no choice is greyed out for want of it
        val player = game.player
        player.scrap = 999
        player.fuelCount = 99
        player.missilesCount = 99
        player.dronesCount = 99

        game.shipUI.debugCloseWindow()
        show(game)
    }

    // A list's events, and those of the lists in it, in order: an
    // umbrella list (XFTL_WILD_STRANGE_ALL, say) plays every event of all
    // its lists, rather than one at random from each
    private fun flatten(list: EventList): List<IEvent> =
        list.events.flatMap { if (it is EventList) flatten(it) else listOf(it) }

    // The next event, at this beacon, with no ship (and nothing left over
    // from the last one), as the console's event command does
    private fun show(game: InGameState) {
        val index = next % events.size
        val event = events[index]
        seen += index
        status = "${event.debugId}: ${index + 1} of ${events.size} in $listName, ${seen.size} of ${events.size} seen"
        println("[events] $status")
        next++

        game.debugRemoveEnemy()
        game.currentBeacon.powerLimitEffects.clear()
        game.currentBeacon.event = event.resolve()
        game.currentBeacon.clearEnvironment()
        game.player.updateScriptedPowerLimits()
        game.shipUI.showEventDialogue(game.currentBeacon.event, Random.nextInt())
    }

    companion object {
        /**
         * What the top right corner shows (see InGameState), in place of
         * debug mode's sector: the event being played, its place in the
         * list, and how many of them have been seen. Null when the viewer's
         * off.
         */
        @JvmStatic
        var status: String? = null
            private set

        // The pause between one event being done and the next
        private const val PAUSE_SECONDS = 0.5f

        @JvmStatic
        fun install(main: MainGame, container: GameContainer) {
            val listName = XftlDebug.eventsDemo ?: return
            val lwjgl = container as? LWJGLGameContainer ?: return
            val demo = EventsDemo(main, listName)
            println("[events] Playing the events of $listName")
            lwjgl.afterRender = demo::afterRender
        }
    }
}
