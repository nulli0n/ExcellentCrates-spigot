package su.nightexpress.excellentcrates.crates.editor.ui.menu.context;

import java.util.Collection;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.engine1.ui.menu.BackwardSupport;
import su.nightexpress.excellentcrates.api.crate.editor.EditableCrateReference;

@NullMarked
public record CrateBrowseMenuContext(Collection<EditableCrateReference> crateRefs,
                                     BackwardNavigator backwardNavigator) implements BackwardSupport {

}
