package su.nightexpress.excellentcrates.crates.hologram.editor.ui.menu.context;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.engine1.ui.menu.BackwardSupport;
import su.nightexpress.excellentcrates.api.crate.registry.CrateReference;

@NullMarked
public record HologramOptionsMenuContext(CrateReference crateRef,
                                         BackwardNavigator backwardNavigator) implements BackwardSupport {

}
