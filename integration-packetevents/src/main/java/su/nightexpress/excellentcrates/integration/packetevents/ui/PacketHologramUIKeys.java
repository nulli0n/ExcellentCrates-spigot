package su.nightexpress.excellentcrates.integration.packetevents.ui;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.integration.packetevents.ui.dialog.context.PacketHologramSettingsDialogContext;
import su.nightexpress.nightcore.ui.dialog.wrap.DialogKey;

@NullMarked
public final class PacketHologramUIKeys {

    public static final DialogKey<PacketHologramSettingsDialogContext> DIALOG_HOLOGRAM_SETTINGS = new DialogKey<>(
        "packethologram.hologram_settings"
    );

    private PacketHologramUIKeys() {
    }

}
