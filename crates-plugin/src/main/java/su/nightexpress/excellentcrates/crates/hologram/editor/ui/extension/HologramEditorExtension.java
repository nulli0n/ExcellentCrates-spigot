package su.nightexpress.excellentcrates.crates.hologram.editor.ui.extension;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.editor.CrateEditorContext;
import su.nightexpress.excellentcrates.api.crate.editor.CrateEditorExtension;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.HologramEditorUIController;
import su.nightexpress.excellentcrates.crates.hologram.lang.HologramsLang;
import su.nightexpress.nightcore.ui.inventory.item.ItemState;
import su.nightexpress.nightcore.ui.inventory.item.MenuItem;
import su.nightexpress.nightcore.util.bukkit.NightItem;

@NullMarked
public class HologramEditorExtension implements CrateEditorExtension {

    private static final Identifier ID = new Identifier("hologram");

    private final HologramEditorUIController controller;

    public HologramEditorExtension(HologramEditorUIController controller) {
        this.controller = controller;
    }

    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public MenuItem createButton(CrateEditorContext context, int slot) {
        return MenuItem.custom()
            .defaultState(ItemState.builder()
                .icon(NightItem.fromType(Material.ARMOR_STAND)
                    .hideAllComponents()
                    .localized(HologramsLang.UI_EXTENSION_BUTTON)
                )
                .action(ctx -> {
                    Player player = ctx.getPlayer();

                    this.controller.onExtensionClick(player, context.crate(), context.crateRef(), context.navigator());
                })
                .build()
            )
            .slots(slot)
            .build();
    }
}
