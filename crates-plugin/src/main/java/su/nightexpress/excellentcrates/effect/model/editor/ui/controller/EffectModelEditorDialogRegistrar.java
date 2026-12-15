package su.nightexpress.excellentcrates.effect.model.editor.ui.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleParser;
import su.nightexpress.engine.component.StartupComponent;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.effect.model.editor.ui.EffectModelEditorUIKeys;
import su.nightexpress.excellentcrates.effect.model.editor.ui.dialog.EffectModelEditorDialog;

@NullMarked
public class EffectModelEditorDialogRegistrar implements StartupComponent {

    private final CoreUIService  coreUI;
    private final ParticleParser parser;

    public EffectModelEditorDialogRegistrar(CoreUIService coreUI, ParticleParser parser) {
        this.coreUI = coreUI;
        this.parser = parser;
    }

    @Override
    public void start() {
        this.coreUI.registerDialog(EffectModelEditorUIKeys.DIALOG_MODEL_EDITOR, new EffectModelEditorDialog(
            parser));
    }
}
