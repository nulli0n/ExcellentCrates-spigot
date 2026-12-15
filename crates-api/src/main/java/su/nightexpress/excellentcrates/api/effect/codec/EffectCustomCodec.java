package su.nightexpress.excellentcrates.api.effect.codec;

import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public interface EffectCustomCodec<T extends EffectModel> {

    T read(ParticleSpec baseParticle, FileConfig config, String path) throws CodecReadException;

    void write(FileConfig config, String path, T value);

    static <T extends EffectModel> EffectCustomCodec<T> stateless(Function<ParticleSpec, T> factory) {
        return new EffectCustomCodec<>() {

            @Override
            public T read(ParticleSpec baseParticle, FileConfig config, String path) {
                return factory.apply(baseParticle);
            }

            @Override
            public void write(FileConfig config, String path, T value) {
                // No custom fields to write for stateless effect models
            }
        };
    }
}