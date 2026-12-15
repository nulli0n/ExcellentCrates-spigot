package su.nightexpress.excellentcrates.effect.data.codec;

import java.util.Objects;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.codec.EffectCustomCodec;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public final class EffectModelCodec<T extends EffectModel> implements ConfigCodec<T> {

    private static final String BASE_PARTICLE_KEY = "base_particle";

    private final ConfigCodec<ParticleSpec> particleCodec;
    private final ParticleSpec              defaultBaseParticle;
    private final EffectCustomCodec<T>      customCodec;

    public EffectModelCodec(ConfigCodec<ParticleSpec> particleCodec,
                            ParticleSpec defaultBaseParticle,
                            EffectCustomCodec<T> customCodec) {
        this.particleCodec = Objects.requireNonNull(particleCodec);
        this.defaultBaseParticle = Objects.requireNonNull(defaultBaseParticle);
        this.customCodec = Objects.requireNonNull(customCodec);
    }

    @Override
    public T read(FileConfig config, String path) throws CodecReadException {
        String particlePath = path + "." + BASE_PARTICLE_KEY;
        ParticleSpec baseParticle = config.getOrSet(particlePath, this.particleCodec, this.defaultBaseParticle);

        return this.customCodec.read(baseParticle, config, path);
    }

    @Override
    public void write(FileConfig config, String path, @NonNull T value) {
        config.set(path + "." + BASE_PARTICLE_KEY, this.particleCodec, value.getBaseParticle());

        this.customCodec.write(config, path, value);
    }
}