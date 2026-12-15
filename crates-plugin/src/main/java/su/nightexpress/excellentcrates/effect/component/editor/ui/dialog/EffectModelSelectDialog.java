package su.nightexpress.excellentcrates.effect.component.editor.ui.dialog;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.id.IdentifierParser;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.excellentcrates.core.SharedPlaceholders;
import su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.context.EffectModelSelectDialogContext;
import su.nightexpress.excellentcrates.effect.lang.EffectsLang;
import su.nightexpress.nightcore.bridge.common.NightNbtHolder;
import su.nightexpress.nightcore.bridge.dialog.wrap.WrappedDialog;
import su.nightexpress.nightcore.bridge.dialog.wrap.button.WrappedActionButton;
import su.nightexpress.nightcore.locale.entry.ButtonLocale;
import su.nightexpress.nightcore.ui.dialog.Dialogs;
import su.nightexpress.nightcore.ui.dialog.build.DialogActions;
import su.nightexpress.nightcore.ui.dialog.build.DialogBases;
import su.nightexpress.nightcore.ui.dialog.build.DialogBodies;
import su.nightexpress.nightcore.ui.dialog.build.DialogButtons;
import su.nightexpress.nightcore.ui.dialog.build.DialogTypes;
import su.nightexpress.nightcore.ui.dialog.wrap.Dialog;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public class EffectModelSelectDialog extends Dialog<EffectModelSelectDialogContext> {

    private static final String ACTION_PROFILE = "profile";
    private static final String KEY_PROFILE    = "profile";

    @Override
    public WrappedDialog create(Player player, EffectModelSelectDialogContext context) {
        Identifier currentTypeId = context.currentTypeId();

        List<WrappedActionButton> buttons = new ArrayList<>();

        context.entries().forEach(entry -> {
            EffectDescriptor<?> descriptor = entry.descriptor();
            EffectDisplay display = entry.display();
            Identifier typeId = descriptor.id();
            boolean isCurrent = currentTypeId != null && typeId.equals(currentTypeId);

            ButtonLocale locale = isCurrent ? EffectsLang.EDITOR_UI_DIALOG_MODEL_SELECT_BUTTON_MODEL_SELECTED : EffectsLang.EDITOR_UI_DIALOG_MODEL_SELECT_BUTTON_MODEL_UNSELECTED;

            PlaceholderContext placeholders = PlaceholderContext.builder()
                .with(SharedPlaceholders.NAME, () -> display.name())
                .with(SharedPlaceholders.DESCRIPTION, () -> String.join("\n", display.description()))
                .build();

            NightNbtHolder nbtHolder = NightNbtHolder.builder()
                .put(KEY_PROFILE, typeId.value())
                .build();

            buttons.add(DialogButtons.action(locale)
                .action(DialogActions.customClick(ACTION_PROFILE, nbtHolder))
                .placeholders(placeholders)
                .build()
            );
        });

        return Dialogs.create(builder -> {
            builder.base(DialogBases.builder(EffectsLang.EDITOR_UI_DIALOG_MODEL_SELECT_TITLE)
                .body(DialogBodies.plain(EffectsLang.EDITOR_UI_DIALOG_MODEL_SELECT_BODY).build())
                .build()
            );

            builder.type(DialogTypes.multiAction(buttons)
                .columns(3)
                .exitAction(DialogButtons.cancel())
                .build()
            );

            builder.handleResponse(ACTION_PROFILE, (viewer, identifier, nbtHolder) -> {
                if (nbtHolder == null) return;

                String rawId = nbtHolder.getText(KEY_PROFILE).orElse(null);
                if (rawId == null) return;

                Identifier selectedId = IdentifierParser.parse(rawId).orElse(currentTypeId);

                context.onSelect().accept(selectedId);
            });
        });
    }
}
