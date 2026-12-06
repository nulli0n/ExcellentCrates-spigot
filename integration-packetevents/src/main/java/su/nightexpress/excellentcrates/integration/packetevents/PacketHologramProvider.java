package su.nightexpress.excellentcrates.integration.packetevents;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.HologramBackendIds;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramHandler;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramType;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditor;
import su.nightexpress.excellentcrates.integration.packetevents.settings.PacketHologramSettings;

@NullMarked
public class PacketHologramProvider implements HologramProvider<PacketHologramSettings> {

    public static final HologramType<PacketHologramSettings> TYPE = new HologramType<>(
        HologramBackendIds.PACKET_EVENTS,
        PacketHologramSettings.class
    );

    private final PacketHologramHandler handler;
    private final PacketHologramEditor  editor;

    public PacketHologramProvider(PacketHologramHandler handler, PacketHologramEditor editor) {
        this.handler = handler;
        this.editor = editor;
    }

    @Override
    public HologramType<PacketHologramSettings> getType() {
        return TYPE;
    }

    @Override
    public HologramHandler<PacketHologramSettings> getHandler() {
        return this.handler;
    }

    @Override
    public HologramEditor<PacketHologramSettings> getEditor() {
        return this.editor;
    }

    @Override
    public PacketHologramSettings createDefault() {
        return new PacketHologramSettings(this);
    }
}
