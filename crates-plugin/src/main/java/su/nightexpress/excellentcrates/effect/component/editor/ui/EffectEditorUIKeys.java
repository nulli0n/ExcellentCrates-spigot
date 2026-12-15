package su.nightexpress.excellentcrates.effect.component.editor.ui;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.MenuKey;
import su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.context.EffectModelSelectDialogContext;
import su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.context.EffectSpawnOptionsDialogContext;
import su.nightexpress.excellentcrates.effect.component.editor.ui.menu.context.EffectEditorMenuContext;
import su.nightexpress.nightcore.ui.dialog.wrap.DialogKey;

@NullMarked
public final class EffectEditorUIKeys {

    public static final MenuKey<EffectEditorMenuContext> MENU_EDITOR = MenuKey.of(
        "effect.editor"
    );

    public static final DialogKey<EffectModelSelectDialogContext> DIALOG_MODEL_SELECT = new DialogKey<>(
        "effect.model_select"
    );

    public static final DialogKey<EffectSpawnOptionsDialogContext> DIALOG_SPAWN_OPTIONS = new DialogKey<>(
        "effect.spawn_options"
    );

    private EffectEditorUIKeys() {
    }
}
