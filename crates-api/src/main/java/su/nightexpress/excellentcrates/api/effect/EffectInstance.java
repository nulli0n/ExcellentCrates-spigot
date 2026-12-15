package su.nightexpress.excellentcrates.api.effect;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpawner;

@NullMarked
public interface EffectInstance {

    void tick(ParticleSpawner spawner);
}
