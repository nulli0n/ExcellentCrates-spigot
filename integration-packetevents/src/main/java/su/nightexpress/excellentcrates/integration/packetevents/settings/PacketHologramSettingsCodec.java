package su.nightexpress.excellentcrates.integration.packetevents.settings;

import org.bukkit.Color;
import org.bukkit.entity.Display.Billboard;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.codec.BukkitColorCodec;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class PacketHologramSettingsCodec implements ConfigCodec<PacketHologramSettings> {

    @Override
    public PacketHologramSettings read(FileConfig config, String path) throws CodecReadException {
        PacketHologramSettings settings = new PacketHologramSettings();

        Billboard billboard = config.getOrSet(path + ".billboard",
            ConfigCodecs.forEnum(Billboard.class),
            Billboard.VERTICAL
        );

        boolean shadow = config.getOrSet(path + ".shadow", ConfigCodecs.BOOLEAN, true);
        boolean seeThrough = config.getOrSet(path + ".see_through", ConfigCodecs.BOOLEAN, false);
        double scale = config.getOrSet(path + ".scale", ConfigCodecs.DOUBLE, 0.8D);
        int lineWidth = config.getOrSet(path + ".line_width", ConfigCodecs.INT, 200);
        int textOpacity = config.getOrSet(path + ".text_opacity", ConfigCodecs.INT, -1);

        Color backgroundColor = config.getOrSet(path + ".background_color",
            BukkitColorCodec.INSTANCE,
            Color.fromARGB(64, 0, 0, 0)
        );

        settings.setBillboard(billboard);
        settings.setShadow(shadow);
        settings.setSeeThrough(seeThrough);
        settings.setScale(scale);
        settings.setLineWidth(lineWidth);
        settings.setTextOpacity(textOpacity);
        settings.setBackgroundColor(backgroundColor);

        return settings;
    }

    @Override
    public void write(FileConfig config, String path, PacketHologramSettings settings) {
        config.set(path + ".billboard", settings.getBillboard());
        config.set(path + ".shadow", settings.isShadow());
        config.set(path + ".see_through", settings.isSeeThrough());
        config.set(path + ".scale", settings.getScale());
        config.set(path + ".line_width", settings.getLineWidth());
        config.set(path + ".text_opacity", settings.getTextOpacity());
        config.set(path + ".background_color", settings.getBackgroundColor());
    }
}
