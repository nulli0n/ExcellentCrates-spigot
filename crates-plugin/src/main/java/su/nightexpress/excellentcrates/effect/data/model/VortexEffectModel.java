package su.nightexpress.excellentcrates.effect.data.model;

import org.bukkit.Location;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.excellentcrates.api.effect.EffectFrames;
import su.nightexpress.excellentcrates.api.effect.EffectType;
import su.nightexpress.excellentcrates.api.effect.particle.ParticleEmitter;
import su.nightexpress.excellentcrates.core.effect.BaseEffectModel;

@NullMarked
public class VortexEffectModel extends BaseEffectModel {

    public static final EffectType<VortexEffectModel> TYPE = EffectType.of("vortex", VortexEffectModel.class);

    private static final int    STRANDS   = 2;
    private static final int    PARTICLES = 170 / 5;
    private static final float  RADIUS    = 1.5F;
    private static final float  CURVE     = 2.0F;
    private static final double ROTATION  = 45 * (Math.PI / 180);

    private static final EffectFrames FRAMES = new EffectFrames(PARTICLES, 1, 10);

    public VortexEffectModel(ParticleSpec baseParticle) {
        super(TYPE, baseParticle);
    }

    @Override
    public EffectFrames getFrames() {
        return FRAMES;
    }

    @Override
    public void emitFrame(Location origin, int step, ParticleEmitter emitter) {
        for (int boost = 0; boost < 3; boost++) {
            for (int strand = 1; strand <= STRANDS; ++strand) {
                float progress = step / (float) PARTICLES;
                double point = CURVE * progress * 2.0f * Math.PI / STRANDS + 2 * Math.PI * strand / STRANDS + ROTATION;
                double addX = Math.cos(point) * progress * RADIUS;
                double addZ = Math.sin(point) * progress * RADIUS;
                double addY = 3.5D - 0.02 * 5 * step;
                Location location = origin.clone().add(addX, addY, addZ);

                emitter.emit(location, this.baseParticle);
            }
        }
    }
}
