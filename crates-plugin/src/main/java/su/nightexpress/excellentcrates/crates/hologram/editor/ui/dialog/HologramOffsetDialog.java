package su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramOffset;
import su.nightexpress.excellentcrates.crates.hologram.component.data.StandardHologramOffset;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog.context.HologramOffsetDialogContext;
import su.nightexpress.excellentcrates.crates.hologram.lang.HologramsLang;
import su.nightexpress.nightcore.bridge.dialog.wrap.WrappedDialog;
import su.nightexpress.nightcore.ui.dialog.Dialogs;
import su.nightexpress.nightcore.ui.dialog.build.DialogActions;
import su.nightexpress.nightcore.ui.dialog.build.DialogBases;
import su.nightexpress.nightcore.ui.dialog.build.DialogBodies;
import su.nightexpress.nightcore.ui.dialog.build.DialogButtons;
import su.nightexpress.nightcore.ui.dialog.build.DialogInputs;
import su.nightexpress.nightcore.ui.dialog.build.DialogTypes;
import su.nightexpress.nightcore.ui.dialog.wrap.Dialog;

@NullMarked
public class HologramOffsetDialog extends Dialog<HologramOffsetDialogContext> {

    private static final String KEY_X = "x";
    private static final String KEY_Y = "y";
    private static final String KEY_Z = "z";

    @Override
    public WrappedDialog create(Player player, HologramOffsetDialogContext context) {
        HologramOffset currentOffset = context.currentOffset();

        return Dialogs.create(builder -> {
            builder.base(DialogBases.builder(HologramsLang.UI_DIALOG_HOLOGRAM_OFFSET_TITLE)
                .body(DialogBodies.plain(HologramsLang.UI_DIALOG_HOLOGRAM_OFFSET_BODY).build())
                .inputs(
                    DialogInputs.text(KEY_X, HologramsLang.UI_DIALOG_HOLOGRAM_OFFSET_INPUT_X)
                        .initial(String.valueOf(currentOffset.getX()))
                        .maxLength(3)
                        .build(),
                    DialogInputs.text(KEY_Y, HologramsLang.UI_DIALOG_HOLOGRAM_OFFSET_INPUT_Y)
                        .initial(String.valueOf(currentOffset.getY()))
                        .maxLength(3)
                        .build(),
                    DialogInputs.text(KEY_Z, HologramsLang.UI_DIALOG_HOLOGRAM_OFFSET_INPUT_Z)
                        .initial(String.valueOf(currentOffset.getZ()))
                        .maxLength(3)
                        .build()
                )
                .build()
            );

            builder.type(DialogTypes.confirmation(DialogButtons.confirm(), DialogButtons.cancel()));

            builder.handleResponse(DialogActions.CONFIRM, (viewer, identifier, nbtHolder) -> {
                if (nbtHolder == null) return;

                double newX = nbtHolder.getDouble(KEY_X, currentOffset.getX());
                double newY = nbtHolder.getDouble(KEY_Y, currentOffset.getY());
                double newZ = nbtHolder.getDouble(KEY_Z, currentOffset.getZ());

                StandardHologramOffset newOffset = new StandardHologramOffset(newX, newY, newZ);

                context.onSubmit().accept(newOffset);
            });
        });
    }

}
