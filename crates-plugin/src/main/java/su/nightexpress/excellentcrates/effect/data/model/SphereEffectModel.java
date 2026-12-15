package su.nightexpress.excellentcrates.effect.data.model;

import org.bukkit.Location;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.excellentcrates.api.effect.EffectFrames;
import su.nightexpress.excellentcrates.api.effect.EffectType;
import su.nightexpress.excellentcrates.api.effect.particle.ParticleEmitter;
import su.nightexpress.excellentcrates.core.effect.BaseEffectModel;

@NullMarked
public class SphereEffectModel extends BaseEffectModel {

    public static final EffectType<SphereEffectModel> TYPE = EffectType.of("sphere", SphereEffectModel.class);

    private static final double DELTA_ANGLE = Math.PI / 10.0;
    private static final int    NUM_CIRCLES = 8;
    private static final int    NUM_POINTS  = 10;

    private static final EffectFrames FRAMES = new EffectFrames(NUM_CIRCLES, 1, 10);

    private record Point3D(double x, double y, double z) {

    }

    public SphereEffectModel(ParticleSpec baseParticle) {
        super(TYPE, baseParticle);
    }

    @Override
    public EffectFrames getFrames() {
        return FRAMES;
    }

    @Override
    public void emitFrame(Location origin, int step, ParticleEmitter emitter) {
        Point3D[] circlePoints = getCircleCoordinates(1D, step);
        for (int point = 0; point < NUM_POINTS; point++) {
            Point3D point3d = circlePoints[point];
            Location location = origin.clone().add(point3d.x, point3d.z + 0.2, point3d.y);

            emitter.emit(location, this.baseParticle);
        }
    }

    private static Point3D[] getCircleCoordinates(double radius, int circleIndex) {
        Point3D[] coordinates = new Point3D[NUM_POINTS];
        double angle = circleIndex * DELTA_ANGLE;
        double cosAngle = Math.cos(angle);
        double sinAngle = Math.sin(angle);
        for (int j = 0; j < NUM_POINTS; j++) {
            double theta = j * 2.0 * Math.PI / NUM_POINTS;
            double x = radius * Math.cos(theta) * cosAngle;
            double y = radius * Math.sin(theta) * cosAngle;
            double z = radius * sinAngle;
            coordinates[j] = new Point3D(x, y, z);
        }
        return coordinates;
    }
}
