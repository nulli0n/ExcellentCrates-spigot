package su.nightexpress.excellentcrates.crates.open.editor.ui.extension;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.editor.CrateEditorContext;
import su.nightexpress.excellentcrates.api.crate.editor.CrateEditorExtension;
import su.nightexpress.excellentcrates.crates.open.editor.ui.CrateOpeningEditorUIController;
import su.nightexpress.excellentcrates.crates.open.lang.CrateOpeningLang;
import su.nightexpress.nightcore.ui.inventory.action.ActionContext;
import su.nightexpress.nightcore.ui.inventory.item.ItemState;
import su.nightexpress.nightcore.ui.inventory.item.MenuItem;
import su.nightexpress.nightcore.util.bukkit.NightItem;

@NullMarked
public class CrateOpeningEditorExtension implements CrateEditorExtension {

    private static final Identifier ID = new Identifier("opening_actions");

    private final CrateOpeningEditorUIController controller;

    public CrateOpeningEditorExtension(CrateOpeningEditorUIController controller) {
        this.controller = controller;
    }

    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public MenuItem createButton(CrateEditorContext ctx, int slot) {
        return MenuItem.button()
            .defaultState(ItemState.builder()
                .icon(NightItem.fromType(Material.FIREWORK_ROCKET)
                    .hideAllComponents()
                    .localized(CrateOpeningLang.EDITOR_UI_EXTENSION_BUTTON)
                )
                .action(context -> this.click(context, ctx))
                .build()
            )
            .slots(slot)
            .build();
    }

    private void click(ActionContext context, CrateEditorContext ctx) {
        Player player = context.getPlayer();

        this.controller.onExtensionClick(player, ctx.crate().id(), ctx.hook(), ctx.navigator());
    }
}
