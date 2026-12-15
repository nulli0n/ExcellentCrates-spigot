package su.nightexpress.excellentcrates.effect.model.editor.ui;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.effect.model.editor.ui.dialog.context.EffectModelEditorDialogContext;
import su.nightexpress.nightcore.ui.dialog.wrap.DialogKey;

@NullMarked
public final class EffectModelEditorUIKeys {

    public static final DialogKey<EffectModelEditorDialogContext<?>> DIALOG_MODEL_EDITOR = new DialogKey<>(
        "effect.model.editor"
    );

    private EffectModelEditorUIKeys() {
    }
}
