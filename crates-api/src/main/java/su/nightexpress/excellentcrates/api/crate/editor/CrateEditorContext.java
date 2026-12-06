package su.nightexpress.excellentcrates.api.crate.editor;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.registry.CrateReference;

@NullMarked
public record CrateEditorContext(Crate crate,
                                 CrateReference crateRef,
                                 CrateEditorHook hook,
                                 BackwardNavigator navigator) {

}
