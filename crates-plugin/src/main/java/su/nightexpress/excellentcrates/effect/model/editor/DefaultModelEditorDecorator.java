package su.nightexpress.excellentcrates.effect.model.editor;

import java.util.List;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.nightcore.bridge.common.NightNbtHolder;
import su.nightexpress.nightcore.bridge.dialog.wrap.input.WrappedDialogInput;

@NullMarked
public interface DefaultModelEditorDecorator<T extends EffectModel> {

    List<WrappedDialogInput> createInputs(@NonNull T model);

    void writeFields(@NonNull T model, NightNbtHolder nbt);

    static <T extends EffectModel> DefaultModelEditorDecorator<T> stateless() {
        return new DefaultModelEditorDecorator<>() {

            @Override
            public List<WrappedDialogInput> createInputs(@NonNull T model) {
                return List.of();
            }

            @Override
            public void writeFields(@NonNull T model, NightNbtHolder nbt) {
                // No-op
            }
        };
    }
}
