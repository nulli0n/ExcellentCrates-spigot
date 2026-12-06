package su.nightexpress.excellentcrates.api.crate.editor;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifiable;
import su.nightexpress.nightcore.ui.inventory.item.MenuItem;

@NullMarked
public interface CrateEditorExtension extends Identifiable {

    MenuItem createButton(CrateEditorContext context, int slot);
}
