package su.nightexpress.excellentcrates.crates.display.editor.ui.menu.context;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.engine1.ui.menu.BackwardSupport;
import su.nightexpress.excellentcrates.api.crate.editor.CrateEditorHook;

@NullMarked
public record CrateDisplaySettingsMenuContext(Identifier crateId,
                                              CrateEditorHook hook,
                                              BackwardNavigator backwardNavigator) implements BackwardSupport {

}
