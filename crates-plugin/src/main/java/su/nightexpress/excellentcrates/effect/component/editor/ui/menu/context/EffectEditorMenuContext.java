package su.nightexpress.excellentcrates.effect.component.editor.ui.menu.context;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.ui.inventory.context.MenuContext;
import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.engine1.ui.menu.BackwardSupport;
import su.nightexpress.excellentcrates.api.crate.editor.EditableCrateReference;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;

@NullMarked
public record EffectEditorMenuContext(EditableCrateReference crateRef,
                                      @Nullable EffectDescriptor<?> descriptor,
                                      @Nullable EffectDisplay display,
                                      BackwardNavigator backwardNavigator) implements MenuContext, BackwardSupport {

}
