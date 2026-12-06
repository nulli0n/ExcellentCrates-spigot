package su.nightexpress.excellentcrates.reward.selectable.component.editor.ui.menu.context;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.engine1.ui.menu.BackwardSupport;
import su.nightexpress.excellentcrates.api.crate.editor.CrateEditorHook;
import su.nightexpress.excellentcrates.api.crate.registry.CrateReference;

@NullMarked
public record SelectiveEditorSettingsMenuContext(CrateReference crateRef,
                                                 CrateEditorHook hook,
                                                 BackwardNavigator backwardNavigator) implements BackwardSupport {

}
