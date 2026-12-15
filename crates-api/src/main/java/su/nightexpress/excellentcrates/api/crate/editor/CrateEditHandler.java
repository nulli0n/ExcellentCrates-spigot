package su.nightexpress.excellentcrates.api.crate.editor;

import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.registry.CrateReference;

@NullMarked
public interface CrateEditHandler {

    ActionResult editCrate(CrateReference crateRef, Function<Crate, ActionResult> modifier);
}
