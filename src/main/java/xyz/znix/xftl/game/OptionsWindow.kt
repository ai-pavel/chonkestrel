package xyz.znix.xftl.game

import xyz.znix.xftl.f
import xyz.znix.xftl.math.ConstPoint
import xyz.znix.xftl.math.IPoint
import xyz.znix.xftl.rendering.Graphics
import xyz.znix.xftl.ui.Label
import xyz.znix.xftl.ui.Slider
import xyz.znix.xftl.ui.UIKitButton
import java.nio.file.Files
import xyz.znix.xftl.ui.WidgetContainer
import kotlin.reflect.KMutableProperty0

class OptionsWindow(val game: InGameState, val close: () -> Unit) : Window() {
    // (the saved game's Export and Import are only where there's a need, the
    // browser version, see SaveTransfer)
    private val widgetTree: WidgetContainer = game.uiLoader.load(
        "options",
        if (SaveTransfer.platform == null) setOf("exportSave", "importSave", "importFailed") else emptySet()
    ).mainWidget

    private val soundSlider = widgetTree.byId["sound"] as Slider
    private val musicSlider = widgetTree.byId["music"] as Slider

    override val size: IPoint get() = widgetTree.root.size

    init {
        if (SaveTransfer.platform != null)
            layOutSaveTransfer()
        buttons += widgetTree.buildButtons(game, this, ConstPoint.ZERO)

        soundSlider.value = game.mainGame.profile.soundVolume
        musicSlider.value = game.mainGame.profile.musicVolume

        soundSlider.changeListener = this::updateVolumes
        musicSlider.changeListener = this::updateVolumes

        widgetTree.addButtonListener("keybinds") {
            game.shipUI.showKeybindWindow()
        }
        widgetTree.addButtonListener("display") {
            game.shipUI.showDisplayWindow()
        }
        widgetTree.addButtonListener("language") {
            game.shipUI.showLanguageWindow()
        }
        widgetTree.addButtonListener("back", this::escapePressed)

        val profile = game.mainGame.profile
        addToggle("mapAllConnections", profile::mapShowAllConnections)
        addToggle("mapFleetForecast", profile::mapShowFleetForecast)

        SaveTransfer.platform?.let(::addSaveTransfer)
    }

    /**
     * The saved game's Export and Import buttons, in a row above the back
     * button, level with the top of the audio window beside them: Export at
     * the left of the column it's in (below the gameplay window), Import at
     * the right, over the back button's edge.
     * They're bordered as it is, and its size (its width's its label's, in
     * the language the game's in), though no wider than half the column,
     * so they don't meet. Their labels are in the biggest font both fit in,
     * in the middle, and the message for a file that isn't a saved game is
     * under them.
     */
    private fun layOutSaveTransfer() {
        val root = widgetTree.root
        val back = widgetTree.byId.getValue("back")
        val export = widgetTree.byId.getValue("exportSave") as UIKitButton
        val import = widgetTree.byId.getValue("importSave") as UIKitButton
        val buttons = listOf(export, import)
        val labels = buttons.map { it.children.filterIsInstance<Label>().single() }

        val columnLeft = export.parentLeft ?: 0
        val columnWidth = root.size.x - columnLeft
        val width = minOf(back.size.x, (columnWidth - SAVE_TRANSFER_GAP) / 2)
        val room = width - 2 * SAVE_TRANSFER_MARGIN
        val fonts = listOf(game.getFont("HL2", 2f), game.getFont("JustinFont12Bold"), game.getFont("JustinFont10"))
        val font = fonts.firstOrNull { font -> labels.all { font.getWidth(it.text) <= room } } ?: fonts.last()

        val top = widgetTree.byId.getValue("audio").position.y - root.position.y
        for ((button, label) in buttons.zip(labels)) {
            button.size.x = width
            button.size.y = back.size.y
            button.parentTop = top
            label.font = font
            label.attemptStretch(width, 0)
            label.parentLeft = 0
            label.parentRight = null
            label.parentTop = (button.size.y - label.size.y) / 2
        }
        export.parentLeft = columnLeft
        export.parentRight = null
        import.parentLeft = null
        import.parentRight = 0

        val failed = widgetTree.byId.getValue("importFailed")
        failed.parentLeft = columnLeft
        failed.parentRight = null
        failed.parentTop = top + back.size.y + SAVE_TRANSFER_GAP
        root.updateLayout()
    }

    // The game being played, if the options were opened from it (rather
    // than the main menu, whose backdrop's a game too)
    private val playedGame: InGameState? get() = game.takeIf { game.mainGame.currentState === game }

    /**
     * Export the saved game, if there is one (the game being played's, saved
     * first, so it's as it is now), and Import one, in the main menu only:
     * a game being played would save over it.
     */
    private fun addSaveTransfer(platform: SaveTransfer.Platform) {
        val export = widgetTree.byId.getValue("exportSave") as UIKitButton
        val import = widgetTree.byId.getValue("importSave") as UIKitButton
        val failed = widgetTree.byId.getValue("importFailed")
        failed.isVisible = false

        playedGame?.let { ContinueSave.save(it) }
        export.disabled = !ContinueSave.exists()
        import.disabled = playedGame != null

        widgetTree.addButtonListener("exportSave") {
            playedGame?.let { ContinueSave.save(it) }
            if (ContinueSave.exists())
                platform.export(SaveTransfer.FILE_NAME, Files.readAllBytes(ContinueSave.file))
        }
        widgetTree.addButtonListener("importSave") {
            platform.pickFile { data ->
                if (ContinueSave.import(data)) {
                    // Back to the main menu, made again, so it can continue it
                    close()
                    game.mainGame.switchToMainMenu()
                } else {
                    failed.isVisible = true
                }
            }
        }
    }

    private fun addToggle(id: String, setting: KMutableProperty0<Boolean>) {
        val button = widgetTree.byId.getValue(id)
        val label = widgetTree.byId[id + "Label"] as Label
        val text = widgetTree.byId.getValue(id + "Text")
        text.position.y = button.position.y + (button.size.y - text.size.y) / 2

        fun updateLabel() {
            label.text = game.translator[if (setting.get()) "xftl_options_on" else "xftl_options_off"]
        }
        updateLabel()

        widgetTree.addButtonListener(id) {
            setting.set(!setting.get())
            updateLabel()
        }
    }

    override fun draw(g: Graphics) {
        g.pushTransform()
        g.translate(position.x.f, position.y.f)

        widgetTree.draw(g)

        g.popTransform()
    }

    override fun escapePressed() {
        updateVolumes()
        game.mainGame.profile.markDirty()

        close()
    }

    private fun updateVolumes() {
        game.mainGame.profile.soundVolume = soundSlider.value
        game.mainGame.profile.musicVolume = musicSlider.value
    }
}

// The gap between the saved game's buttons, and between them and the back
// button (see OptionsWindow.layOutSaveTransfer)
private const val SAVE_TRANSFER_GAP = 8

// The least gap either side of a saved game button's label, inside its
// border
private const val SAVE_TRANSFER_MARGIN = 7
