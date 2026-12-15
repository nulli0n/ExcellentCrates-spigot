package su.nightexpress.excellentcrates.effect.model;

import java.util.List;

import org.bukkit.Particle;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.excellentcrates.api.effect.codec.EffectCustomCodec;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistrar;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistration;
import su.nightexpress.excellentcrates.effect.data.model.BeaconEffectModel;
import su.nightexpress.excellentcrates.effect.data.model.HelixEffectModel;
import su.nightexpress.excellentcrates.effect.data.model.PulsarEffectModel;
import su.nightexpress.excellentcrates.effect.data.model.SphereEffectModel;
import su.nightexpress.excellentcrates.effect.data.model.SpiralEffectModel;
import su.nightexpress.excellentcrates.effect.data.model.VortexEffectModel;
import su.nightexpress.excellentcrates.effect.model.editor.DefaultModelEditor;

@NullMarked
public final class DefaultEffectModels {

    public static void registerDefaults(EffectRegistrar registrar, CoreUIService coreUI) {
        registrar.register(ctx -> new EffectRegistration<>(
            HelixEffectModel.TYPE,
            new EffectDisplay("Helix", List.of()),
            ctx.particleParser().fromBukkit(Particle.FLAME, null),
            HelixEffectModel::new,
            DefaultModelEditor.stateless(coreUI),
            EffectCustomCodec.stateless(HelixEffectModel::new)
        ));

        registrar.register(ctx -> new EffectRegistration<>(
            BeaconEffectModel.TYPE,
            new EffectDisplay("Beacon", List.of()),
            ctx.particleParser().fromBukkit(Particle.FLAME, null),
            BeaconEffectModel::new,
            DefaultModelEditor.stateless(coreUI),
            EffectCustomCodec.stateless(BeaconEffectModel::new)
        ));

        registrar.register(ctx -> new EffectRegistration<>(
            PulsarEffectModel.TYPE,
            new EffectDisplay("Pulsar", List.of()),
            ctx.particleParser().fromBukkit(Particle.FLAME, null),
            PulsarEffectModel::new,
            DefaultModelEditor.stateless(coreUI),
            EffectCustomCodec.stateless(PulsarEffectModel::new)
        ));

        registrar.register(ctx -> new EffectRegistration<>(
            SphereEffectModel.TYPE,
            new EffectDisplay("Sphere", List.of()),
            ctx.particleParser().fromBukkit(Particle.FLAME, null),
            SphereEffectModel::new,
            DefaultModelEditor.stateless(coreUI),
            EffectCustomCodec.stateless(SphereEffectModel::new)
        ));

        registrar.register(ctx -> new EffectRegistration<>(
            SpiralEffectModel.TYPE,
            new EffectDisplay("Spiral", List.of()),
            ctx.particleParser().fromBukkit(Particle.FLAME, null),
            SpiralEffectModel::new,
            DefaultModelEditor.stateless(coreUI),
            EffectCustomCodec.stateless(SpiralEffectModel::new)
        ));

        registrar.register(ctx -> new EffectRegistration<>(
            VortexEffectModel.TYPE,
            new EffectDisplay("Vortex", List.of()),
            ctx.particleParser().fromBukkit(Particle.FLAME, null),
            VortexEffectModel::new,
            DefaultModelEditor.stateless(coreUI),
            EffectCustomCodec.stateless(VortexEffectModel::new)
        ));
    }

    private DefaultEffectModels() {
    }
}
