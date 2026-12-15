package su.nightexpress.excellentcrates.effect.instance.impl;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;
import su.nightexpress.engine.bukkit.particle.ParticleSpawner;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.effect.EffectFrames;
import su.nightexpress.excellentcrates.api.effect.EffectInstance;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.crate.EffectComponent;
import su.nightexpress.excellentcrates.api.effect.particle.ParticleEmitter;
import su.nightexpress.nightcore.util.LocationUtil;
import su.nightexpress.nightcore.util.geodata.pos.ChunkPos;

@NullMarked
public class DefaultEffectInstance implements EffectInstance {

    private final Crate         crate;
    private final CratePosition position;
    private final ChunkPos      chunkPos;

    private @Nullable World    cachedWorld;
    private @Nullable Location cachedLocation;

    private int currentStep;
    private int pauseTicksLeft;

    public DefaultEffectInstance(Crate crate, CratePosition position) {
        this.crate = crate;
        this.position = position;
        this.chunkPos = position.position().toChunkPos();
        this.currentStep = 0;
        this.pauseTicksLeft = 0;
    }

    private @Nullable World getWorld() {
        World world = this.cachedWorld;
        if (world == null) {
            world = Bukkit.getWorld(this.position.worldKey().bukkit());
            if (world == null) return null;

            this.cachedWorld = world;
        }
        return world;
    }

    @Override
    public void tick(ParticleSpawner spawner) {
        World world = this.getWorld();
        if (world == null) return;
        if (!this.chunkPos.isLoaded(world)) {
            return;
        }

        EffectComponent component = this.crate.getComponentOrNull(CrateComponentKeys.EFFECT);
        if (component == null || !component.isEnabled()) return;

        // Dynamic lookup allows hot-reloading configurations mid-animation
        EffectModel model = component.getModel();
        EffectFrames frames = model.getFrames();

        if (this.pauseTicksLeft > 0) {
            this.pauseTicksLeft--;
            return;
        }

        if (this.currentStep % frames.tickInterval() != 0) {
            this.currentStep++;
            return;
        }

        Location location = this.cachedLocation;
        if (location == null) {
            location = LocationUtil.setCenter2D(this.position.position().toLocation(world));
            this.cachedLocation = location;
        }

        ParticleSpawnOptions spawnOptions = component.getParticleSpawnOptions();
        ParticleEmitter emitter = (loc, particle) -> spawner.spawn(particle, loc, spawnOptions);

        model.emitFrame(location.clone(), this.currentStep, emitter);

        this.currentStep++;

        if (this.currentStep >= frames.maxFrames()) {
            this.currentStep = 0;
            this.pauseTicksLeft = frames.pauseTicks();
        }
    }
}
