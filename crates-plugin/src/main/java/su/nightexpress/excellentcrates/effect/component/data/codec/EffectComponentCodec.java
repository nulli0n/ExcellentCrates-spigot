package su.nightexpress.excellentcrates.effect.component.data.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.crate.EffectComponent;
import su.nightexpress.excellentcrates.effect.component.data.DefaultEffectComponent;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class EffectComponentCodec implements ConfigCodec<EffectComponent> {

    private final ConfigCodec<EffectModel> modelCodec;

    public EffectComponentCodec(ConfigCodec<EffectModel> modelCodec) {
        this.modelCodec = modelCodec;
    }

    @Override
    public EffectComponent read(FileConfig config, String path) throws CodecReadException {
        boolean enabled = config.getOrSet(path + ".enabled", ConfigCodecs.BOOLEAN, true);
        EffectModel model = config.get(path + ".model", this.modelCodec);
        if (model == null) {
            throw new CodecReadException("Invalid effect model settings");
        }

        ParticleSpawnOptions spawnOptions = config.getOrSet(path + ".spawn_options",
            ConfigCodecs.PARTICLE_SPAWN_OPTIONS,
            ParticleSpawnOptions.SINGLE
        );

        return new DefaultEffectComponent(enabled, model, spawnOptions);
    }

    @Override
    public void write(FileConfig config, String path, EffectComponent value) {
        config.set(path + ".enabled", ConfigCodecs.BOOLEAN, value.isEnabled());
        config.set(path + ".model", this.modelCodec, value.getModel());
        config.set(path + ".spawn_options", ConfigCodecs.PARTICLE_SPAWN_OPTIONS, value.getParticleSpawnOptions());
    }
}
