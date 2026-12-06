package su.nightexpress.excellentcrates.reward.selectable.component.editor.extension;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.editor.CrateEditorContext;
import su.nightexpress.excellentcrates.api.crate.editor.CrateEditorExtension;
import su.nightexpress.excellentcrates.api.reward.selectable.SelectableRewardsComponent;
import su.nightexpress.excellentcrates.core.SharedPlaceholders;
import su.nightexpress.excellentcrates.reward.selectable.component.editor.ui.SelectiveEditorUIController;
import su.nightexpress.excellentcrates.reward.selectable.lang.SelectableLang;
import su.nightexpress.nightcore.core.config.CoreLang;
import su.nightexpress.nightcore.ui.inventory.item.ItemState;
import su.nightexpress.nightcore.ui.inventory.item.MenuItem;
import su.nightexpress.nightcore.util.bukkit.NightItem;

@NullMarked
public class SelectiveEditorExtension implements CrateEditorExtension {

    private static final Identifier ID = new Identifier("selective");

    private final SelectiveEditorUIController uiController;

    public SelectiveEditorExtension(SelectiveEditorUIController uiController) {
        this.uiController = uiController;
    }

    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public MenuItem createButton(CrateEditorContext editorContext, int slot) {
        SelectableRewardsComponent component = editorContext.crate().getComponentOrNull(
            CrateComponentKeys.SELECTABLE_REWARDS);
        boolean enabled = component != null && component.isEnabled();

        return MenuItem.custom()
            .defaultState(ItemState.builder()
                .icon(NightItem.fromType(Material.RECOVERY_COMPASS)
                    .hideAllComponents()
                    .localized(SelectableLang.EDITOR_UI_EXTENSION_BUTTON)
                    .replace(ctx -> ctx
                        .with(SharedPlaceholders.STATE, () -> CoreLang.STATE_ENABLED_DISALBED.get(enabled))
                    )
                )
                .action(ctx -> this.click(ctx.getPlayer(), editorContext))
                .build()
            )
            .slots(slot)
            .build();
    }

    private void click(Player player, CrateEditorContext ctx) {
        this.uiController.onExtensionClick(player, ctx.crate(), ctx.hook(), ctx.navigator());
    }
}
