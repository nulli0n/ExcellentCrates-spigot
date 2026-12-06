package su.nightexpress.excellentcrates.crates.hologram.component.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramOffset;
import su.nightexpress.excellentcrates.crates.hologram.component.data.StandardHologramOffset;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class HologramOffsetCodec implements ConfigCodec<HologramOffset> {

    public static final HologramOffsetCodec INSTANCE = new HologramOffsetCodec();

    @Override
    public HologramOffset read(FileConfig config, String path) throws CodecReadException {
        double x = config.getOrSet(path + ".x", ConfigCodecs.DOUBLE, 0.0);
        double y = config.getOrSet(path + ".y", ConfigCodecs.DOUBLE, 0.7);
        double z = config.getOrSet(path + ".z", ConfigCodecs.DOUBLE, 0.0);
        float pitch = config.getOrSet(path + ".pitch", ConfigCodecs.DOUBLE, 0.0).floatValue();
        float yaw = config.getOrSet(path + ".yaw", ConfigCodecs.DOUBLE, 0.0).floatValue();

        return new StandardHologramOffset(x, y, z, pitch, yaw);
    }

    @Override
    public void write(FileConfig config, String path, HologramOffset value) {
        config.set(path + ".x", value.getX());
        config.set(path + ".y", value.getY());
        config.set(path + ".z", value.getZ());
        config.set(path + ".pitch", value.getPitch());
        config.set(path + ".yaw", value.getYaw());
    }
}
