package su.nightexpress.excellentcrates.api.crate.editor;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.excellentcrates.api.crate.Crate;

@NullMarked
public record CrateEditorContext(Crate crate,
                                 EditableCrateReference crateRef,
                                 CrateEditorHook hook,
                                 BackwardNavigator navigator) {

}
