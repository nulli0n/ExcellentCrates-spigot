package su.nightexpress.excellentcrates.api.effect.registry;

import org.bukkit.Particle;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleParser;
import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public interface EffectRegistrationContext {

    ParticleParser particleParser();

    ConfigCodec<ParticleSpec> particleCodec();

    default ParticleSpec simpleParticle(Particle particle) {
        return this.particleParser().fromBukkit(particle, null);
    }
}