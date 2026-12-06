package su.nightexpress.excellentcrates.crates.hologram.editor.ui.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.StartupComponent;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.HologramEditorUIKeys;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog.HologramOffsetDialog;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog.HologramTextDialog;

@NullMarked
public class HologramEditorDialogRegistrar implements StartupComponent {

    private final CoreUIService coreUI;

    public HologramEditorDialogRegistrar(CoreUIService coreUI) {
        this.coreUI = coreUI;
    }

    @Override
    public void start() {
        this.coreUI.registerDialog(HologramEditorUIKeys.DIALOG_HOLOGRAM_TEXT,
            new HologramTextDialog()
        );

        this.coreUI.registerDialog(HologramEditorUIKeys.DIALOG_HOLOGRAM_OFFSET,
            new HologramOffsetDialog()
        );
    }
}
