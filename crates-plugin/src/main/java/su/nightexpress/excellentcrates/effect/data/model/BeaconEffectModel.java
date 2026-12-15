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
public class BeaconEffectModel extends BaseEffectModel {

    public static final EffectType<BeaconEffectModel> TYPE = EffectType.of("beacon", BeaconEffectModel.class);

    private static final EffectFrames FRAMES = new EffectFrames(40, 3, 10);

    public BeaconEffectModel(ParticleSpec baseParticle) {
        super(TYPE, baseParticle);
    }

    @Override
    public EffectFrames getFrames() {
        return FRAMES;
    }

    @Override
    public void emitFrame(Location origin, int step, ParticleEmitter emitter) {
        double x = 2 * Math.PI / 7D * step;
        for (int yStep = step; yStep > Math.max(0, step - 25); --yStep) {
            Location location = EffectUtils.getPointOnCircle(origin, true, x, 0.55, yStep * 0.75);

            emitter.emit(location, this.baseParticle);
        }
    }
}
