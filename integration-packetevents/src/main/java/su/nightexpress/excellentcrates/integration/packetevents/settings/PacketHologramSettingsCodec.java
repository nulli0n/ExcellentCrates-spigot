package su.nightexpress.excellentcrates.integration.packetevents.settings;

import org.bukkit.Color;
import org.bukkit.entity.Display.Billboard;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.integration.packetevents.PacketHologramProvider;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class PacketHologramSettingsCodec implements ConfigCodec<PacketHologramSettings> {

    private final PacketHologramProvider provider;

    public PacketHologramSettingsCodec(PacketHologramProvider provider) {
        this.provider = provider;
    }

    @Override
    public PacketHologramSettings read(FileConfig config, String path) throws CodecReadException {
        PacketHologramSettings settings = new PacketHologramSettings(this.provider);

        Billboard billboard = config.getOrSet(HologramSettingsSchema.BILLBOARD);
        boolean shadow = config.getOrSet(HologramSettingsSchema.SHADOW);
        boolean seeThrough = config.getOrSet(HologramSettingsSchema.SEE_THROUGH);
        double scale = config.getOrSet(HologramSettingsSchema.SCALE);
        int lineWidth = config.getOrSet(HologramSettingsSchema.LINE_WIDTH);
        int textOpacity = config.getOrSet(HologramSettingsSchema.TEXT_OPACITY);
        Color backgroundColor = config.getOrSet(HologramSettingsSchema.BACKGROUND_COLOR);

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
