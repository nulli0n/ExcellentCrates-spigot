package su.nightexpress.excellentcrates.effect.component.editor.ui.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.StartupComponent;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.effect.component.editor.ui.EffectEditorUIKeys;
import su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.EffectModelSelectDialog;

@NullMarked
public class EffectComponentEditorDialogRegistrar implements StartupComponent {

    private final CoreUIService coreUI;

    public EffectComponentEditorDialogRegistrar(CoreUIService coreUI) {
        this.coreUI = coreUI;
    }

    @Override
    public void start() {
        this.coreUI.registerDialog(EffectEditorUIKeys.DIALOG_MODEL_SELECT,
            new EffectModelSelectDialog()
        );
    }
}
