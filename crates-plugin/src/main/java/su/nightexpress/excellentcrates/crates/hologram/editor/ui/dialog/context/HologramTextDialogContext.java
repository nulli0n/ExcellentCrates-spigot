package su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog.context;

import java.util.List;
import java.util.function.Consumer;

import org.jspecify.annotations.NullMarked;

@NullMarked
public record HologramTextDialogContext(List<String> currentText, Consumer<List<String>> callback) {

}
