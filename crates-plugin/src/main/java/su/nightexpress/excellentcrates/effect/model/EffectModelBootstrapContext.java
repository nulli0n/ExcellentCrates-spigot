package su.nightexpress.excellentcrates.effect.model;

import su.nightexpress.engine.bootstrap.context.NamedBootstrapContext;
import su.nightexpress.engine.bukkit.particle.ParticleParser;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.effect.model.editor.ui.controller.EffectModelEditorDialogRegistrar;

public class EffectModelBootstrapContext extends NamedBootstrapContext {

    private static final Identifier ID   = new Identifier("effect.model");
    private static final String     NAME = "Models";

    public EffectModelBootstrapContext(CoreUIService coreUI, ParticleParser parser) {
        super(ID, NAME);

        this.addComponent(new EffectModelEditorDialogRegistrar(coreUI, parser));
    }
}
