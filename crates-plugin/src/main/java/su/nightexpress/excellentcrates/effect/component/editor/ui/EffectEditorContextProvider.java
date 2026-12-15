package su.nightexpress.excellentcrates.effect.component.editor.ui;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.excellentcrates.api.crate.editor.EditableCrateReference;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.crate.EffectComponent;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistry;
import su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.context.EffectModelSelectDialogContext;
import su.nightexpress.excellentcrates.effect.component.editor.ui.menu.context.EffectEditorMenuContext;

@NullMarked
public class EffectEditorContextProvider {

    private final EffectRegistry effectRegistry;

    public EffectEditorContextProvider(EffectRegistry effectRegistry) {
        this.effectRegistry = effectRegistry;
    }

    public EffectEditorMenuContext createEditorMenuContext(EditableCrateReference crateRef,
                                                           EffectComponent component,
                                                           BackwardNavigator navigator) {
        EffectModel model = component.getModel();
        EffectDescriptor<?> descriptor = this.effectRegistry.getDescriptor(model.getTypeId());
        EffectDisplay display = descriptor == null ? null : this.effectRegistry.getDisplayOrDefault(descriptor);

        return new EffectEditorMenuContext(crateRef, descriptor, display, navigator);
    }

    public EffectModelSelectDialogContext createModelSelectDialogContext(@Nullable Identifier currentTypeId,
                                                                         Consumer<EffectDescriptor<?>> onSelect) {
        List<EffectModelSelectDialogContext.Entry<?>> entries = new ArrayList<>();

        this.effectRegistry.getDescriptors().stream()
            .sorted(Comparator.comparing(EffectDescriptor::idString))
            .forEach(descriptor -> entries.add(new EffectModelSelectDialogContext.Entry<>(
                descriptor,
                this.effectRegistry.getDisplayOrDefault(descriptor)
            )));

        Consumer<Identifier> onSelectId = id -> {
            EffectDescriptor<?> descriptor = this.effectRegistry.getDescriptor(id);
            if (descriptor != null) {
                onSelect.accept(descriptor);
            }
        };

        return new EffectModelSelectDialogContext(currentTypeId, entries, onSelectId);
    }
}
