package su.nightexpress.excellentcrates.api.effect.particle;

import org.bukkit.Location;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;

@NullMarked
@FunctionalInterface
public interface ParticleEmitter {

    void emit(Location location, ParticleSpec particle);
}