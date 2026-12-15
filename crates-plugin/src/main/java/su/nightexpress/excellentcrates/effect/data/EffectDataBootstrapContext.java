package su.nightexpress.excellentcrates.effect.data;

import java.nio.file.Path;
import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bootstrap.EngineServices;
import su.nightexpress.engine.bootstrap.context.NamedBootstrapContext;
import su.nightexpress.engine.bukkit.particle.ParticleParser;
import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.engine.bukkit.particle.ParticleSystem;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.plugin.PluginPaths;
import su.nightexpress.engine.service.ServiceRegistry;
import su.nightexpress.excellentcrates.api.bootstrap.CratesCodecsRegistrar;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.EffectType;
import su.nightexpress.excellentcrates.api.effect.codec.EffectCustomCodec;
import su.nightexpress.excellentcrates.api.effect.editor.EffectEditor;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistrar;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistration;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistrationContext;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistry;
import su.nightexpress.excellentcrates.effect.data.codec.EffectModelCodec;
import su.nightexpress.excellentcrates.effect.data.controller.EffectDisplayLoadController;
import su.nightexpress.excellentcrates.effect.registry.DefaultEffectRegistrationContext;
import su.nightexpress.excellentcrates.effect.registry.DefaultEffectRegistry;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class EffectDataBootstrapContext extends NamedBootstrapContext {

    private static final Identifier ID   = new Identifier("effect.data");
    private static final String     NAME = "Data";

    private static final String DIR_EFFECTS = "effects";

    public final EffectRegistry  effectRegistry;
    public final EffectRegistrar effectRegistrar;

    public EffectDataBootstrapContext(ServiceRegistry services, CratesCodecsRegistrar codecs,
                                      ParticleSystem particles) {
        super(ID, NAME);
        this.effectRegistry = new DefaultEffectRegistry();

        PluginPaths paths = services.require(EngineServices.PATHS);
        Path effectDir = paths.objectDir(DIR_EFFECTS);

        ParticleParser particleParser = particles.parser();
        ConfigCodec<ParticleSpec> particleCodec = particles.codec();

        EffectRegistrationContext regContext = new DefaultEffectRegistrationContext(particleParser, particleCodec);

        this.effectRegistrar = new EffectRegistrar() {

            @Override
            public <T extends EffectModel> void register(Function<EffectRegistrationContext, EffectRegistration<T>> factory) {
                EffectRegistration<T> reg = factory.apply(regContext);

                EffectType<T> type = reg.type();
                EffectDisplay baseDisplay = reg.defaultDisplay();
                EffectCustomCodec<T> customCodec = reg.customCodec();
                EffectEditor<T> editor = reg.editor();
                ParticleSpec baseParticle = reg.defaultBaseParticle();
                Function<ParticleSpec, T> modelFactory = reg.modelFactory();

                EffectDescriptor<T> descriptor = new EffectDescriptor<>(
                    type, baseDisplay, baseParticle, editor, modelFactory
                );

                ConfigCodec<T> fullCodec = new EffectModelCodec<>(particleCodec, baseParticle, customCodec);

                if (effectRegistry.hasDefaultDescriptor()) {
                    effectRegistry.registerDescriptor(descriptor);
                }
                else {
                    effectRegistry.registerDefaultDescriptor(descriptor);
                }

                codecs.registerEffect(type.id(), type.type(), fullCodec);
            }
        };

        this.addComponent(new EffectDisplayLoadController(effectDir, effectRegistry));
    }
}
