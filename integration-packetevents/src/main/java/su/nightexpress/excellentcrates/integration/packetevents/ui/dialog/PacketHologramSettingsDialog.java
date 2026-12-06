package su.nightexpress.excellentcrates.integration.packetevents.ui.dialog;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.entity.Display.Billboard;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.integration.packetevents.lang.PacketHologramLang;
import su.nightexpress.excellentcrates.integration.packetevents.settings.PacketHologramSettings;
import su.nightexpress.excellentcrates.integration.packetevents.ui.dialog.context.PacketHologramSettingsDialogContext;
import su.nightexpress.nightcore.bridge.dialog.wrap.WrappedDialog;
import su.nightexpress.nightcore.bridge.dialog.wrap.input.single.WrappedSingleOptionEntry;
import su.nightexpress.nightcore.ui.dialog.Dialogs;
import su.nightexpress.nightcore.ui.dialog.build.DialogActions;
import su.nightexpress.nightcore.ui.dialog.build.DialogBases;
import su.nightexpress.nightcore.ui.dialog.build.DialogBodies;
import su.nightexpress.nightcore.ui.dialog.build.DialogButtons;
import su.nightexpress.nightcore.ui.dialog.build.DialogInputs;
import su.nightexpress.nightcore.ui.dialog.build.DialogTypes;
import su.nightexpress.nightcore.ui.dialog.wrap.Dialog;
import su.nightexpress.nightcore.util.Enums;
import su.nightexpress.nightcore.util.LowerCase;

@NullMarked
public class PacketHologramSettingsDialog extends Dialog<PacketHologramSettingsDialogContext> {

    private static final String KEY_BILLBOARD = "billboard";

    @Override
    public WrappedDialog create(Player player, PacketHologramSettingsDialogContext context) {
        PacketHologramSettings settings = context.settings();

        List<WrappedSingleOptionEntry> billboardEntries = new ArrayList<>();
        for (Billboard billboard : Billboard.values()) {
            String id = LowerCase.internal(billboard.name());
            String localized = PacketHologramLang.ENUM_BILLBOARD.get().get(billboard);
            boolean initial = settings.getBillboard() == billboard;

            billboardEntries.add(new WrappedSingleOptionEntry(id, localized, initial));
        }

        return Dialogs.create(builder -> {
            builder.base(DialogBases.builder(PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_TITLE)
                .body(DialogBodies.plain(PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_BODY).build())
                .inputs(
                    DialogInputs.singleOption(
                        KEY_BILLBOARD,
                        PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_INPUT_BILLBOARD,
                        billboardEntries
                    ).build()
                )
                .build()
            );

            builder.type(DialogTypes.confirmation(DialogButtons.confirm(), DialogButtons.cancel()));

            builder.handleResponse(DialogActions.CONFIRM, (viewer, identifier, nbtHolder) -> {
                if (nbtHolder == null) return;

                String billboardId = nbtHolder.getText(KEY_BILLBOARD, settings.getBillboard().name());
                Billboard selectedBillboard = Enums.parse(billboardId, Billboard.class).orElse(settings.getBillboard());
                settings.setBillboard(selectedBillboard);

                context.callback().accept(settings);
            });
        });
    }
}
