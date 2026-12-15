package su.nightexpress.excellentcrates.effect.registry;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleParser;
import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistrationContext;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public record DefaultEffectRegistrationContext(ParticleParser particleParser,
                                               ConfigCodec<ParticleSpec> particleCodec) implements EffectRegistrationContext {

}
