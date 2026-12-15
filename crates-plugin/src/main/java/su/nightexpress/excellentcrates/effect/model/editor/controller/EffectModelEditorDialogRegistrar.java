package su.nightexpress.excellentcrates.effect.model.editor.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleParser;
import su.nightexpress.engine.component.StartupComponent;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.effect.model.editor.EffectModelEditorDialog;
import su.nightexpress.excellentcrates.effect.model.editor.EffectModelEditorUIKeys;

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
