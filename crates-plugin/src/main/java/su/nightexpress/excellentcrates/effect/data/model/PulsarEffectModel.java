package su.nightexpress.excellentcrates.effect.data.model;

import org.bukkit.Location;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.excellentcrates.api.effect.EffectFrames;
import su.nightexpress.excellentcrates.api.effect.EffectType;
import su.nightexpress.excellentcrates.api.effect.particle.ParticleEmitter;
import su.nightexpress.excellentcrates.core.effect.BaseEffectModel;
import su.nightexpress.excellentcrates.effect.util.EffectUtils;

@NullMarked
public class PulsarEffectModel extends BaseEffectModel {

    public static final EffectType<PulsarEffectModel> TYPE = EffectType.of("pulsar", PulsarEffectModel.class);

    private static final EffectFrames FRAMES = new EffectFrames(38, 2, 10);

    public PulsarEffectModel(ParticleSpec baseParticle) {
        super(TYPE, baseParticle);
    }

    @Override
    public EffectFrames getFrames() {
        return FRAMES;
    }

    @Override
    public void emitFrame(Location origin, int step, ParticleEmitter emitter) {
        Location shifted = origin.clone().add(0, -0.8D, 0);
        double y = (0.5 + step * 0.15) % 3.0;
        for (int point = 0; point < y * 10.0; ++point) {
            double x = 2 * Math.PI / (y * 10.0) * point;
            Location location = EffectUtils.getPointOnCircle(shifted.clone(), false, x, y, 1.0);
            emitter.emit(location, this.baseParticle);
        }
    }
}
