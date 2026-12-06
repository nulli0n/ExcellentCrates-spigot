package su.nightexpress.excellentcrates.crates.hologram.editor.ui;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.MenuKey;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog.context.HologramOffsetDialogContext;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog.context.HologramTextDialogContext;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.menu.context.HologramOptionsMenuContext;
import su.nightexpress.nightcore.ui.dialog.wrap.DialogKey;

@NullMarked
public final class HologramEditorUIKeys {

    public static final MenuKey<HologramOptionsMenuContext> MENU_OPTIONS = MenuKey.of(
        "crate.holograms.editor.options"
    );

    public static final DialogKey<HologramTextDialogContext> DIALOG_HOLOGRAM_TEXT = new DialogKey<>(
        "crate.holograms.editor.text"
    );

    public static final DialogKey<HologramOffsetDialogContext> DIALOG_HOLOGRAM_OFFSET = new DialogKey<>(
        "crate.holograms.editor.offset"
    );

    private HologramEditorUIKeys() {
    }
}
