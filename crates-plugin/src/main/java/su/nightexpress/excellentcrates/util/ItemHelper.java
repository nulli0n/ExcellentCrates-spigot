package su.nightexpress.excellentcrates.util;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.core.lang.Lang;
import su.nightexpress.nightcore.integration.item.AdaptedItem;
import su.nightexpress.nightcore.integration.item.ItemBridge;
import su.nightexpress.nightcore.integration.item.ItemProviderKeys;
import su.nightexpress.nightcore.integration.item.bukkit.BukkitItemProvider;
import su.nightexpress.nightcore.util.bukkit.NightItem;

@NullMarked
public final class ItemHelper {

    private ItemHelper() {
    }

    public static ItemStack createPlaceholder() {
        return NightItem.fromType(Material.BARRIER)
            .hideAllComponents()
            .localized(Lang.UI_ITEM_PLACEHOLDER)
            .getItemStack();
    }

    public static ItemStack toItemStack(AdaptedItem item) {
        return item.createOptional().orElse(createPlaceholder());
    }

    public static boolean isCustom(ItemStack itemStack) {
        return !isNativeOnly(itemStack);
    }

    public static boolean isMixed(ItemStack itemStack) {
        return ItemBridge.get().isMixed(itemStack);
    }

    public static boolean isNativeOnly(ItemStack itemStack) {
        return ItemBridge.get().isNativeOnly(itemStack);
    }

    public static AdaptedItem bukkit(ItemStack itemStack) {
        return ItemBridge.get().adapt(itemStack, BukkitItemProvider.INSTANCE).orElseThrow();
    }

    public static AdaptedItem bukkitIfMixed(ItemStack itemStack) {
        if (isMixed(itemStack)) {
            return bukkitIfFromCrates(itemStack);
        }

        return adapt(itemStack);
    }

    public static AdaptedItem bukkitIfFromCrates(ItemStack itemStack) {
        if (ItemBridge.get().isHandledBy(itemStack, ItemProviderKeys.EXCELLENT_CRATES)) {
            return bukkit(itemStack);
        }

        return adapt(itemStack);
    }

    public static AdaptedItem adapt(ItemStack itemStack) {
        return ItemBridge.get().adapt(itemStack);
    }
}
