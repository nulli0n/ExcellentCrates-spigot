package su.nightexpress.excellentcrates.effect.component.editor.ui.dialog;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;
import su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.context.EffectSpawnOptionsDialogContext;
import su.nightexpress.excellentcrates.effect.lang.EffectLocale;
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
public class EffectSpawnOptionsDialog extends Dialog<EffectSpawnOptionsDialogContext> {

    private static final String KEY_COUNT    = "count";
    private static final String KEY_SPREAD_X = "spread_x";
    private static final String KEY_SPREAD_Y = "spread_y";
    private static final String KEY_SPREAD_Z = "spread_z";
    private static final String KEY_SPEED    = "speed";

    @Override
    public WrappedDialog create(Player player, EffectSpawnOptionsDialogContext context) {
        ParticleSpawnOptions currentOptions = context.currentOptions();

        return Dialogs.create(builder -> {
            builder.base(DialogBases.builder(EffectLocale.DIALOG_SPAWN_OPTIONS_TITLE)
                .body(DialogBodies.plain(EffectLocale.DIALOG_SPAWN_OPTIONS_BODY).build())
                .inputs(
                    DialogInputs.numberRange(KEY_COUNT, EffectLocale.DIALOG_SPAWN_OPTIONS_INPUT_COUNT, 1, 200)
                        .step(1F)
                        .initial((float) currentOptions.count())
                        .build(),
                    DialogInputs.numberRange(KEY_SPREAD_X, EffectLocale.DIALOG_SPAWN_OPTIONS_INPUT_SPREAD_X, 0, 4)
                        .step(0.01F)
                        .initial((float) currentOptions.offsetX())
                        .build(),
                    DialogInputs.numberRange(KEY_SPREAD_Y, EffectLocale.DIALOG_SPAWN_OPTIONS_INPUT_SPREAD_Y, 0, 4)
                        .step(0.01F)
                        .initial((float) currentOptions.offsetY())
                        .build(),
                    DialogInputs.numberRange(KEY_SPREAD_Z, EffectLocale.DIALOG_SPAWN_OPTIONS_INPUT_SPREAD_Z, 0, 4)
                        .step(0.01F)
                        .initial((float) currentOptions.offsetZ())
                        .build(),
                    DialogInputs.numberRange(KEY_SPEED, EffectLocale.DIALOG_SPAWN_OPTIONS_INPUT_SPEED, 0, 2)
                        .step(0.01F)
                        .initial((float) currentOptions.speed())
                        .build()
                )
                .build()
            );

            builder.type(DialogTypes.confirmation(DialogButtons.confirm(), DialogButtons.cancel()));

            builder.handleResponse(DialogActions.CONFIRM, (viewer, identifier, nbtHolder) -> {
                if (nbtHolder == null) return;

                int count = nbtHolder.getInt(KEY_COUNT, currentOptions.count());
                double spreadX = nbtHolder.getDouble(KEY_SPREAD_X, currentOptions.offsetX());
                double spreadY = nbtHolder.getDouble(KEY_SPREAD_Y, currentOptions.offsetY());
                double spreadZ = nbtHolder.getDouble(KEY_SPREAD_Z, currentOptions.offsetZ());
                double speed = nbtHolder.getDouble(KEY_SPEED, currentOptions.speed());

                ParticleSpawnOptions newOptions = new ParticleSpawnOptions(count, spreadX, spreadY, spreadZ, speed);
                context.onSubmit().accept(newOptions);
            });
        });
    }
}
