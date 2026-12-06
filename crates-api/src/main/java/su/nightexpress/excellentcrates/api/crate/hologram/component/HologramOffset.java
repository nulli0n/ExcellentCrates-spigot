package su.nightexpress.excellentcrates.api.crate.hologram.component;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface HologramOffset {

    double getX();

    double getY();

    double getZ();

    float getPitch();

    float getYaw();

    HologramOffset withX(double x);

    HologramOffset withY(double y);

    HologramOffset withZ(double z);

    HologramOffset withPitch(float pitch);

    HologramOffset withYaw(float yaw);
}
