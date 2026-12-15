package su.nightexpress.excellentcrates.api.effect;

import org.bukkit.Location;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.effect.particle.ParticleEmitter;

@NullMarked
public interface EffectModel {

    Identifier getTypeId();

    EffectFrames getFrames();

    ParticleSpec getBaseParticle();

    void setBaseParticle(ParticleSpec particle);

    void emitFrame(Location origin, int step, ParticleEmitter emitter);
}
