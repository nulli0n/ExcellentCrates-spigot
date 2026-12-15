package su.nightexpress.excellentcrates.effect.component.editor.ui.menu;

import java.util.List;
import java.util.stream.IntStream;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.MenuType;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.editor.EditableCrateReference;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.excellentcrates.api.effect.crate.EffectComponent;
import su.nightexpress.excellentcrates.core.SharedPlaceholders;
import su.nightexpress.excellentcrates.effect.component.editor.ui.EffectEditorUIController;
import su.nightexpress.excellentcrates.effect.component.editor.ui.menu.context.EffectEditorMenuContext;
import su.nightexpress.excellentcrates.effect.lang.EffectsLang;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.core.config.CoreLang;
import su.nightexpress.nightcore.locale.entry.IconLocale;
import su.nightexpress.nightcore.ui.inventory.action.ActionContext;
import su.nightexpress.nightcore.ui.inventory.item.ItemState;
import su.nightexpress.nightcore.ui.inventory.item.MenuItem;
import su.nightexpress.nightcore.ui.inventory.menu.AbstractObjectMenu;
import su.nightexpress.nightcore.ui.inventory.viewer.ViewerContext;
import su.nightexpress.nightcore.util.bukkit.NightItem;

@NullMarked
public class EffectEditorMenu extends AbstractObjectMenu<EffectEditorMenuContext> {

    private final EffectEditorUIController uiController;

    public EffectEditorMenu(CratesPlugin plugin,
                            EffectEditorUIController uiController) {
        super(plugin, MenuType.GENERIC_9X4, EffectsLang.EDITOR_UI_INVENTORY_COMPONENT_TITLE
            .text(), EffectEditorMenuContext.class);
        this.uiController = uiController;
    }

    @Override
    public void defineDefaultLayout() {
        this.addBackgroundItem(Material.GRAY_STAINED_GLASS_PANE, IntStream.range(0, 27).toArray());
        this.addBackgroundItem(Material.BLACK_STAINED_GLASS_PANE, IntStream.range(27, 36).toArray());

        this.addBackButton(this::handleBack, 27);
    }

    @Override
    protected void onClick(ViewerContext context, InventoryClickEvent event) {

    }

    @Override
    protected void onClose(ViewerContext context, InventoryCloseEvent event) {

    }

    @Override
    protected void onDrag(ViewerContext context, InventoryDragEvent event) {

    }

    @Override
    protected void onLoad(FileConfig config) {

    }

    @Override
    public void registerActions() {

    }

    @Override
    public void registerConditions() {

    }

    @Override
    public void onPrepare(ViewerContext context, InventoryView view, Inventory inventory, List<MenuItem> items) {
        EffectEditorMenuContext menuContext = this.getObject(context);

        Crate crate = menuContext.crateRef().get();
        if (crate == null) return;

        EffectComponent component = crate.getComponentOrNull(CrateComponentKeys.EFFECT);
        if (component == null) return;

        boolean currentState = component.isEnabled();
        EffectDescriptor<?> descriptor = menuContext.descriptor();
        EffectDisplay display = menuContext.display();

        boolean hasModel = descriptor != null && display != null;
        IconLocale modelIcon = hasModel ? EffectsLang.EDITOR_UI_INVENTORY_COMPONENT_BUTTON_MODEL_SET : EffectsLang.EDITOR_UI_INVENTORY_COMPONENT_BUTTON_MODEL_UNSET;

        items.add(MenuItem.custom()
            .defaultState(ItemState.builder()
                .icon(NightItem.fromType(Material.LIME_DYE)
                    .hideAllComponents()
                    .localized(EffectsLang.EDITOR_UI_INVENTORY_COMPONENT_BUTTON_STATE)
                    .replace(ctx -> ctx
                        .with(SharedPlaceholders.STATE, () -> CoreLang.STATE_ENABLED_DISALBED.get(true))
                    )
                )
                .action(ctx -> this.handleComponentState(ctx, false))
                .condition(ctx -> currentState)
                .build()
            )
            .state("disabled", ItemState.builder()
                .icon(NightItem.fromType(Material.GRAY_DYE)
                    .hideAllComponents()
                    .localized(EffectsLang.EDITOR_UI_INVENTORY_COMPONENT_BUTTON_STATE)
                    .replace(ctx -> ctx
                        .with(SharedPlaceholders.STATE, () -> CoreLang.STATE_ENABLED_DISALBED.get(false))
                    )
                )
                .action(ctx -> this.handleComponentState(ctx, true))
                .condition(ctx -> !currentState)
                .build()
            )
            .slots(10)
            .build()
        );

        items.add(MenuItem.custom()
            .defaultState(ItemState.builder()
                .icon(NightItem.fromType(Material.BLAZE_POWDER)
                    .hideAllComponents()
                    .localized(modelIcon)
                    .replace(ctx -> {
                        if (display == null) return;

                        ctx.with(SharedPlaceholders.NAME, display::name);
                        ctx.with(SharedPlaceholders.DESCRIPTION, () -> {
                            return String.join("\n", display.description());
                        });
                    })
                )
                .action(ctx -> this.handleComponentProfileKey(ctx))
                .build()
            )
            .slots(12)
            .build()
        );

        items.add(MenuItem.custom()
            .defaultState(ItemState.builder()
                .icon(NightItem.fromType(Material.GLOWSTONE_DUST)
                    .hideAllComponents()
                    .localized(EffectsLang.EDITOR_UI_INVENTORY_COMPONENT_BUTTON_SETTINGS)
                )
                .action(ctx -> this.uiController.handleModelEditClick(ctx.getPlayer(), menuContext))
                .build()
            )
            .slots(14)
            .build()
        );

        items.add(MenuItem.custom()
            .defaultState(ItemState.builder()
                .icon(NightItem.fromType(Material.REDSTONE)
                    .hideAllComponents()
                    .localized(EffectsLang.EDITOR_UI_INVENTORY_COMPONENT_BUTTON_SPAWN_OPTIONS)
                )
                .action(ctx -> this.uiController.handleSpawnOptionsClick(ctx.getPlayer(), menuContext))
                .build()
            )
            .slots(16)
            .build()
        );
    }

    @Override
    public void onReady(ViewerContext context, InventoryView view, Inventory inventory) {

    }

    @Override
    public void onRender(ViewerContext context, InventoryView view, Inventory inventory) {

    }

    private void handleBack(ActionContext context) {
        EffectEditorMenuContext menuContext = this.getObject(context);

        menuContext.moveBackward(context.getPlayer());
    }

    private void handleComponentState(ActionContext context, boolean newState) {
        Player player = context.getPlayer();
        EffectEditorMenuContext menuContext = this.getObject(context);
        EditableCrateReference crateRef = menuContext.crateRef();

        if (this.uiController.handleToggleClick(player, crateRef, newState)) {
            this.refresh(player);
        }
    }

    private void handleComponentProfileKey(ActionContext context) {
        Player player = context.getPlayer();
        EffectEditorMenuContext menuContext = this.getObject(context);

        this.uiController.handleModelClick(player, menuContext);
    }
}
