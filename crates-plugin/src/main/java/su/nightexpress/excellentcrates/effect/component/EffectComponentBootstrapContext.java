package su.nightexpress.excellentcrates.effect.component;

import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bootstrap.context.NamedBootstrapContext;
import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessageDispatcher;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.crate.EffectComponent;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistry;
import su.nightexpress.excellentcrates.effect.component.data.DefaultEffectComponent;
import su.nightexpress.excellentcrates.effect.component.data.codec.EffectComponentCodec;
import su.nightexpress.excellentcrates.effect.component.data.extension.EffectComponentDataExtension;
import su.nightexpress.excellentcrates.effect.component.editor.ui.EffectEditorContextProvider;
import su.nightexpress.excellentcrates.effect.component.editor.ui.EffectEditorUIController;
import su.nightexpress.excellentcrates.effect.component.editor.ui.controller.EffectComponentEditorDialogRegistrar;
import su.nightexpress.excellentcrates.effect.component.editor.ui.controller.EffectComponentEditorMenuRegistrar;
import su.nightexpress.excellentcrates.effect.component.editor.ui.extension.EffectComponentEditorExtension;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class EffectComponentBootstrapContext extends NamedBootstrapContext {

    private static final Identifier ID   = new Identifier("effect.crate.component");
    private static final String     NAME = "Component";

    private final EffectComponentDataExtension   dataExtension;
    private final EffectComponentEditorExtension editorExtension;

    public EffectComponentBootstrapContext(CratesPlugin plugin,
                                           CoreUIService coreUI,
                                           CrateMessageDispatcher dispatcher,
                                           EffectRegistry effectRegistry,
                                           ConfigCodec<EffectModel> modelCodec) {
        super(ID, NAME);

        Supplier<EffectComponent> defaultEffectFactory = () -> {
            EffectDescriptor<?> defaultDescriptor = effectRegistry.findDefaultDescriptor().orElseThrow();
            EffectModel defaultModel = defaultDescriptor.createDefault();
            return new DefaultEffectComponent(true, defaultModel, ParticleSpawnOptions.SINGLE);
        };

        EffectComponentCodec codec = new EffectComponentCodec(modelCodec);

        EffectEditorContextProvider contextProvider = new EffectEditorContextProvider(effectRegistry);
        EffectEditorUIController uiController = new EffectEditorUIController(
            coreUI, dispatcher, contextProvider
        );

        this.dataExtension = new EffectComponentDataExtension(defaultEffectFactory, codec);
        this.editorExtension = new EffectComponentEditorExtension(uiController);

        this.addComponent(new EffectComponentEditorDialogRegistrar(coreUI));
        this.addComponent(new EffectComponentEditorMenuRegistrar(plugin, coreUI, uiController));
    }

    public EffectComponentDataExtension getDataExtension() {
        return this.dataExtension;
    }

    public EffectComponentEditorExtension getEditorExtension() {
        return this.editorExtension;
    }
}
