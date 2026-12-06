package su.nightexpress.excellentcrates.integration.packetevents;

import java.util.function.Consumer;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditor;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditorContext;
import su.nightexpress.excellentcrates.integration.packetevents.settings.PacketHologramSettings;
import su.nightexpress.excellentcrates.integration.packetevents.ui.PacketHologramUIKeys;
import su.nightexpress.excellentcrates.integration.packetevents.ui.dialog.context.PacketHologramSettingsDialogContext;

@NullMarked
public class PacketHologramEditor implements HologramEditor<PacketHologramSettings> {

    private final CoreUIService coreUI;

    public PacketHologramEditor(CoreUIService coreUI) {
        this.coreUI = coreUI;
    }

    @Override
    public ActionResult openEditor(Player player,
                                   HologramEditorContext<PacketHologramSettings> context,
                                   Consumer<HologramSettings> onSubmit) {
        PacketHologramSettings settings = context.currentSettings();
        PacketHologramSettingsDialogContext dialogContext = new PacketHologramSettingsDialogContext(settings, onSubmit);

        return this.coreUI.showDialog(player, PacketHologramUIKeys.DIALOG_HOLOGRAM_SETTINGS, dialogContext, null);
    }
}
