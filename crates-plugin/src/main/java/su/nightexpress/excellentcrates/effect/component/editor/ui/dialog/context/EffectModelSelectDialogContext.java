package su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.context;

import java.util.List;
import java.util.function.Consumer;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.excellentcrates.api.effect.EffectModel;

@NullMarked
public record EffectModelSelectDialogContext(@Nullable Identifier currentTypeId,
                                             List<Entry<?>> entries,
                                             Consumer<Identifier> onSelect) {

    public record Entry<T extends EffectModel>(EffectDescriptor<T> descriptor, EffectDisplay display) {
    }
}
