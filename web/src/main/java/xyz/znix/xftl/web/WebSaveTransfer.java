package xyz.znix.xftl.web;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.teavm.jso.JSBody;
import org.teavm.jso.JSFunctor;
import org.teavm.jso.JSObject;
import org.teavm.jso.typedarrays.ArrayBuffer;
import org.teavm.jso.typedarrays.Int8Array;
import xyz.znix.xftl.game.SaveTransfer;

/**
 * The browser version's saved game, out of the browser and back (see
 * SaveTransfer and the options window's Export and Import): its saves are
 * in the browser's IndexedDB (see WebSaves), out of the player's reach, so
 * this downloads the saved game as a file, and reads one the player picks.
 */
final class WebSaveTransfer implements SaveTransfer.Platform {
    @Override
    public void export(@NotNull String name, @NotNull byte[] data) {
        download(name, Int8Array.copyFromJavaArray(data));
    }

    @Override
    public void pickFile(@NotNull Function1<? super byte[], Unit> done) {
        pick(data -> {
            byte[] bytes = Int8Array.create(data).copyToJavaArray();
            done.invoke(bytes);
            // Keep it in IndexedDB now, rather than in a few seconds
            WebSaves.sync();
        });
    }

    @JSFunctor
    interface Picked extends JSObject {
        void picked(ArrayBuffer data);
    }

    @JSBody(params = {"name", "data"}, script = ""
            + "var blob = new Blob([new Uint8Array(data.buffer, data.byteOffset, data.length)], {type: 'application/xml'});"
            + "var link = document.createElement('a');"
            + "link.href = URL.createObjectURL(blob);"
            + "link.download = name;"
            + "document.body.appendChild(link);"
            + "link.click();"
            + "setTimeout(function () { URL.revokeObjectURL(link.href); link.remove(); }, 1000);")
    private static native void download(String name, Int8Array data);

    // (nothing's called if the player closes the dialog without picking one)
    @JSBody(params = "picked", script = ""
            + "var input = document.createElement('input');"
            + "input.type = 'file';"
            + "input.accept = '.xml,application/xml,text/xml';"
            + "input.onchange = function () {"
            + "  var file = input.files && input.files[0];"
            + "  if (file) file.arrayBuffer().then(function (data) { picked(data); });"
            + "};"
            + "input.click();")
    private static native void pick(Picked picked);
}
