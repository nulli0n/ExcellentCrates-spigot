package su.nightexpress.excellentcrates.effect.data.model;

import org.bukkit.Location;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.excellentcrates.api.effect.EffectFrames;
import su.nightexpress.excellentcrates.api.effect.EffectType;
import su.nightexpress.excellentcrates.api.effect.particle.ParticleEmitter;
import su.nightexpress.excellentcrates.core.effect.BaseEffectModel;

@NullMarked
public class SpiralEffectModel extends BaseEffectModel {

    public static final EffectType<SpiralEffectModel> TYPE = EffectType.of("spiral", SpiralEffectModel.class);

    private static final double RADIUS           = 1.0;
    private static final double VERTICAL_SPACING = 0.1;
    private static final double START_ANGLE      = 0.0;
    private static final double END_ANGLE        = 6 * Math.PI;
    private static final int    NUM_POINTS       = 50;

    private static final EffectFrames FRAMES = new EffectFrames(NUM_POINTS, 1, 10);

    public SpiralEffectModel(ParticleSpec baseParticle) {
        super(TYPE, baseParticle);
    }

    @Override
    public EffectFrames getFrames() {
        return FRAMES;
    }

    @Override
    public void emitFrame(Location origin, int step, ParticleEmitter emitter) {
        double deltaAngle = (END_ANGLE - START_ANGLE) / NUM_POINTS;
        double angle = START_ANGLE + step * deltaAngle;
        double x = RADIUS * Math.cos(angle);
        double z = RADIUS * Math.sin(angle);
        double y = VERTICAL_SPACING * angle;
        Location location = origin.clone().add(x, y, z);

        emitter.emit(location, this.baseParticle);
    }
}
