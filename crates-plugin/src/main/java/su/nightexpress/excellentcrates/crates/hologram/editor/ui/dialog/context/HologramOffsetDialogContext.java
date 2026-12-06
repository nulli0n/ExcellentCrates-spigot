package su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog.context;

import java.util.function.Consumer;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramOffset;

@NullMarked
public record HologramOffsetDialogContext(HologramOffset currentOffset, Consumer<HologramOffset> onSubmit) {

}
