package su.nightexpress.excellentcrates.integration.packetevents;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.HologramBackendIds;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramRenderer;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramType;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditor;
import su.nightexpress.excellentcrates.integration.packetevents.settings.PacketHologramSettings;
import su.nightexpress.excellentcrates.integration.packetevents.settings.PacketHologramSettingsCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class PacketHologramProvider implements HologramProvider<PacketHologramSettings> {

    public static final HologramType<PacketHologramSettings> TYPE = new HologramType<>(
        HologramBackendIds.PACKET_EVENTS,
        PacketHologramSettings.class
    );

    private final PacketHologramRenderer      handler;
    private final PacketHologramEditor        editor;
    private final PacketHologramSettingsCodec codec;

    public PacketHologramProvider(PacketHologramRenderer handler, PacketHologramEditor editor,
                                  PacketHologramSettingsCodec codec) {
        this.handler = handler;
        this.editor = editor;
        this.codec = codec;
    }

    @Override
    public HologramType<PacketHologramSettings> getType() {
        return TYPE;
    }

    @Override
    public HologramRenderer<PacketHologramSettings> getRenderer() {
        return this.handler;
    }

    @Override
    public HologramEditor<PacketHologramSettings> getEditor() {
        return this.editor;
    }

    @Override
    public ConfigCodec<PacketHologramSettings> getCodec() {
        return this.codec;
    }

    @Override
    public PacketHologramSettings createDefault() {
        return new PacketHologramSettings();
    }
}
