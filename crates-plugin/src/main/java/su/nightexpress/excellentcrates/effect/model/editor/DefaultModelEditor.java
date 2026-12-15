package su.nightexpress.excellentcrates.effect.model.editor;

import java.util.function.Consumer;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.editor.EffectEditor;
import su.nightexpress.excellentcrates.api.effect.editor.EffectEditorContext;
import su.nightexpress.excellentcrates.effect.model.editor.ui.EffectModelEditorUIKeys;
import su.nightexpress.excellentcrates.effect.model.editor.ui.dialog.context.EffectModelEditorDialogContext;

@NullMarked
public class DefaultModelEditor<T extends EffectModel> implements EffectEditor<T> {

    private final CoreUIService                  coreUI;
    private final DefaultModelEditorDecorator<T> decorator;

    public DefaultModelEditor(CoreUIService coreUI, DefaultModelEditorDecorator<T> decorator) {
        this.coreUI = coreUI;
        this.decorator = decorator;
    }

    public static <T extends EffectModel> DefaultModelEditor<T> stateless(CoreUIService coreUI) {
        return new DefaultModelEditor<>(coreUI, DefaultModelEditorDecorator.stateless());
    }

    @Override
    public ActionResult openEditor(Player player, EffectEditorContext<T> context) {
        return this.openEditor(player, context, null);
    }

    private ActionResult openEditor(Player player, EffectEditorContext<T> context, @Nullable String error) {
        Consumer<String> onError = errorMsg -> {
            this.openEditor(player, context, errorMsg);
        };

        EffectModelEditorDialogContext<T> dialogContext = new EffectModelEditorDialogContext<>(
            context.currentModel(),
            decorator,
            error,
            onError,
            context.onSubmit()
        );

        return coreUI.showDialog(player, EffectModelEditorUIKeys.DIALOG_MODEL_EDITOR, dialogContext, null);
    }
}
