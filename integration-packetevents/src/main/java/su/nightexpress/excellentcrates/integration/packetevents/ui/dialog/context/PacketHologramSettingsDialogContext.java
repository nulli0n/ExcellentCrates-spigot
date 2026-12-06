package su.nightexpress.excellentcrates.integration.packetevents.ui.dialog.context;

import java.util.function.Consumer;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.integration.packetevents.settings.PacketHologramSettings;

@NullMarked
public record PacketHologramSettingsDialogContext(PacketHologramSettings settings,
                                                  Consumer<HologramSettings> callback) {

}
