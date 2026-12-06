package su.nightexpress.excellentcrates.crates.hologram.component.data;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramOffset;

@NullMarked
public class StandardHologramOffset implements HologramOffset {

    public static final StandardHologramOffset DEFAULT = new StandardHologramOffset(0, 0.7, 0, 0f, 0f);

    private final double x;
    private final double y;
    private final double z;
    private final float  pitch;
    private final float  yaw;

    public StandardHologramOffset(double x, double y, double z, float pitch, float yaw) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.pitch = pitch;
        this.yaw = yaw;
    }

    @Override
    public double getX() {
        return x;
    }

    @Override
    public double getY() {
        return y;
    }

    @Override
    public double getZ() {
        return z;
    }

    @Override
    public float getPitch() {
        return pitch;
    }

    @Override
    public float getYaw() {
        return yaw;
    }

    @Override
    public HologramOffset withX(double x) {
        return new StandardHologramOffset(x, this.y, this.z, this.pitch, this.yaw);
    }

    @Override
    public HologramOffset withY(double y) {
        return new StandardHologramOffset(this.x, y, this.z, this.pitch, this.yaw);
    }

    @Override
    public HologramOffset withZ(double z) {
        return new StandardHologramOffset(this.x, this.y, z, this.pitch, this.yaw);
    }

    @Override
    public HologramOffset withPitch(float pitch) {
        return new StandardHologramOffset(this.x, this.y, this.z, pitch, this.yaw);
    }

    @Override
    public HologramOffset withYaw(float yaw) {
        return new StandardHologramOffset(this.x, this.y, this.z, this.pitch, yaw);
    }
}
