package su.nightexpress.excellentcrates.api.crate.editor;

import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.registry.CrateReference;

@NullMarked
public class EditableCrateReference extends CrateReference {

    private final CrateEditHandler editHandler;

    public EditableCrateReference(CrateReference crateRef, CrateEditHandler editHandler) {
        super(crateRef);
        this.editHandler = editHandler;
    }

    public ActionResult edit(Function<Crate, ActionResult> modifier) {
        return this.editHandler.editCrate(this, modifier);
    }

    CrateEditHandler editHandler() {
        return this.editHandler;
    }
}
