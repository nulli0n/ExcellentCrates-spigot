package su.nightexpress.excellentcrates.effect.model.editor.ui.dialog.context;

import java.util.function.Consumer;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.effect.model.editor.DefaultModelEditorDecorator;

@NullMarked
public record EffectModelEditorDialogContext<T extends EffectModel>(T currentModel,
                                                                    DefaultModelEditorDecorator<T> decorator,
                                                                    @Nullable String error,
                                                                    Consumer<String> onError,
                                                                    Consumer<T> onSubmit) {

}
