package su.nightexpress.excellentcrates.effect;

import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine.bukkit.nms.NmsNbtContext;
import su.nightexpress.engine.bukkit.particle.ParticleSystem;
import su.nightexpress.excellentcrates.api.CratesFeature;
import su.nightexpress.excellentcrates.api.bootstrap.CratesCodecsRegistrar;
import su.nightexpress.excellentcrates.api.bootstrap.CratesPreBootstrapRegistrar;

@NullMarked
public class EffectsFeature implements CratesFeature {

    private static final Logger LOGGER = LoggerFactory.getLogger(EffectsFeature.class);

    @Override
    public void install(CratesPreBootstrapRegistrar registrar) {
        try {
            NmsNbtContext nbtContext = NmsNbtContext.create();
            ParticleSystem particleSystem = ParticleSystem.create(nbtContext);

            CratesCodecsRegistrar codecs = registrar.codecs();

            registrar.registerModule(new EffectsModuleBootstrap(codecs, particleSystem));
        }
        catch (IllegalStateException ex) {
            LOGGER.error("Failed to install EffectsFeature", ex);
        }
    }
}
