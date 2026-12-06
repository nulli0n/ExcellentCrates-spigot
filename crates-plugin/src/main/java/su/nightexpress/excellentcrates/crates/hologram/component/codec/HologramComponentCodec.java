package su.nightexpress.excellentcrates.crates.hologram.component.codec;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramComponent;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramOffset;
import su.nightexpress.excellentcrates.crates.hologram.component.StandardHologramComponent;
import su.nightexpress.excellentcrates.crates.hologram.component.data.StandardHologramOffset;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class HologramComponentCodec implements ConfigCodec<HologramComponent> {

    private final ConfigCodec<HologramSettings> codec;

    public HologramComponentCodec(ConfigCodec<HologramSettings> codec) {
        this.codec = codec;
    }

    @Override
    public HologramComponent read(FileConfig config, String path) throws CodecReadException {
        boolean enabled = config.getOrSet(path + ".enabled", ConfigCodecs.BOOLEAN, true);
        List<String> text = config.getOrSet(path + ".text", ConfigCodecs.STRING_LIST, List.of());
        HologramOffset yOffset = config.getOrSet(path + ".offset", HologramOffsetCodec.INSTANCE,
            StandardHologramOffset.DEFAULT);

        HologramSettings settings = config.get(path + ".settings", this.codec);
        if (settings == null) {
            throw new CodecReadException("Failed to read HologramSettings");
        }

        return new StandardHologramComponent(enabled, text, yOffset, settings);
    }

    @Override
    public void write(FileConfig config, String path, HologramComponent value) {
        config.set(path + ".enabled", value.isEnabled());
        config.set(path + ".text", value.getText());
        config.set(path + ".offset", HologramOffsetCodec.INSTANCE, value.getOffset());
        config.set(path + ".settings", this.codec, value.getSettings());
    }
}
