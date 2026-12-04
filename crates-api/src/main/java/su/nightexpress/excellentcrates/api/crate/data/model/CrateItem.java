package su.nightexpress.excellentcrates.api.crate.data.model;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.integration.item.AdaptedItem;

@NullMarked
public interface CrateItem {

    AdaptedItem getItem();

    void setItem(AdaptedItem item);

    boolean isStackable();

    void setStackable(boolean stackable);

    boolean isUseDisplay();

    void setUseDisplay(boolean useDisplay);
}
