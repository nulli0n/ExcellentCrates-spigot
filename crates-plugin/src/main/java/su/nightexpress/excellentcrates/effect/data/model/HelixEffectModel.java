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
public class HelixEffectModel extends BaseEffectModel {

    public static final EffectType<HelixEffectModel> TYPE = EffectType.of("helix", HelixEffectModel.class);

    private static final EffectFrames FRAMES = new EffectFrames(24, 1, 10);

    public HelixEffectModel(ParticleSpec baseParticle) {
        super(TYPE, baseParticle);
    }

    @Override
    public EffectFrames getFrames() {
        return FRAMES;
    }

    @Override
    public void emitFrame(Location origin, int step, ParticleEmitter emitter) {
        Location location = origin.add(0, 0.05D, 0);

        double x = Math.PI / 10 * step;
        double z = step * 0.1 % 2.5;
        double y = 0.75;

        Location left = EffectUtils.getPointOnCircle(location, true, x, y, z);
        Location right = EffectUtils.getPointOnCircle(location, true, x - Math.PI, y, z);

        emitter.emit(left, this.baseParticle);
        emitter.emit(right, this.baseParticle);
    }
}
