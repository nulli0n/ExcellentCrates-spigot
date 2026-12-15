package su.nightexpress.excellentcrates.api.crate.editor;

import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.excellentcrates.api.crate.Crate;

@NullMarked
@FunctionalInterface
@Deprecated
public interface CrateEditorHook {

    ActionResult modify(Function<Crate, ActionResult> modifier);
}
