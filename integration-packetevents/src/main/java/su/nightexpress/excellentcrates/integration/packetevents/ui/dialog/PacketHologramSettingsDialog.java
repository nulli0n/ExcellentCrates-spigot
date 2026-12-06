package su.nightexpress.excellentcrates.integration.packetevents.ui.dialog;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.entity.Display.Billboard;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.codec.BukkitColorCodec;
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

    private static final String KEY_BILLBOARD        = "billboard";
    private static final String KEY_SHADOW           = "shadow";
    private static final String KEY_SEE_THROUGH      = "see_through";
    private static final String KEY_SCALE            = "scale";
    private static final String KEY_LINE_WIDTH       = "line_width";
    private static final String KEY_TEXT_OPACITY     = "text_opacity";
    private static final String KEY_BACKGROUND_COLOR = "background_color";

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
                    DialogInputs.singleOption(KEY_BILLBOARD,
                        PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_INPUT_BILLBOARD,
                        billboardEntries)
                        .build(),
                    DialogInputs.boolOption(KEY_SHADOW,
                        PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_INPUT_SHADOW,
                        settings.isShadow())
                        .build(),
                    DialogInputs.boolOption(KEY_SEE_THROUGH,
                        PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_INPUT_SEE_THROUGH,
                        settings.isSeeThrough())
                        .build(),
                    DialogInputs.text(KEY_SCALE,
                        PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_INPUT_SCALE)
                        .initial(String.valueOf(settings.getScale()))
                        .maxLength(3)
                        .build(),
                    DialogInputs.text(KEY_LINE_WIDTH,
                        PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_INPUT_LINE_WIDTH)
                        .initial(String.valueOf(settings.getLineWidth()))
                        .maxLength(3)
                        .build(),
                    DialogInputs.numberRange(KEY_TEXT_OPACITY,
                        PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_INPUT_TEXT_OPACITY, 0, 255)
                        .initial((float) settings.getTextOpacity())
                        .step(1F)
                        .build(),
                    DialogInputs.text(KEY_BACKGROUND_COLOR,
                        PacketHologramLang.DIALOG_HOLOGRAM_SETTINGS_INPUT_BACKGROUND_COLOR)
                        .initial(BukkitColorCodec.serialize(settings.getBackgroundColor()))
                        .maxLength(16)
                        .build()
                )
                .build()
            );

            builder.type(DialogTypes.confirmation(DialogButtons.confirm(), DialogButtons.cancel()));

            builder.handleResponse(DialogActions.CONFIRM, (viewer, identifier, nbtHolder) -> {
                if (nbtHolder == null) return;

                settings.setBillboard(nbtHolder.getText(KEY_BILLBOARD)
                    .flatMap(id -> Enums.parse(id, Billboard.class))
                    .orElse(settings.getBillboard())
                );

                settings.setShadow(nbtHolder.getBoolean(KEY_SHADOW, settings.isShadow()));
                settings.setSeeThrough(nbtHolder.getBoolean(KEY_SEE_THROUGH, settings.isSeeThrough()));
                settings.setScale(nbtHolder.getDouble(KEY_SCALE, settings.getScale()));
                settings.setLineWidth(nbtHolder.getInt(KEY_LINE_WIDTH, settings.getLineWidth()));
                settings.setTextOpacity(nbtHolder.getInt(KEY_TEXT_OPACITY, settings.getTextOpacity()));
                settings.setBackgroundColor(nbtHolder.getText(KEY_BACKGROUND_COLOR)
                    .map(BukkitColorCodec::deserialize)
                    .orElse(settings.getBackgroundColor())
                );

                context.callback().accept(settings);
            });
        });
    }
}
