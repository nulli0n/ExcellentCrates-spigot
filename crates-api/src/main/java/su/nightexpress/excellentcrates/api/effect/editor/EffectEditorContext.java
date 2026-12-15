package su.nightexpress.excellentcrates.api.effect.editor;

import java.util.function.Consumer;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.effect.EffectModel;

@NullMarked
public record EffectEditorContext<T extends EffectModel>(T currentModel, Consumer<T> onSubmit) {

}
