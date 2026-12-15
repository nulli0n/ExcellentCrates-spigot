package su.nightexpress.excellentcrates.crates.editor.ui.menu.context;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.engine1.ui.menu.BackwardSupport;
import su.nightexpress.excellentcrates.api.crate.editor.EditableCrateReference;

@NullMarked
public record CrateOptionsMenuContext(EditableCrateReference crateRef,
                                      BackwardNavigator backwardNavigator) implements BackwardSupport {

}
