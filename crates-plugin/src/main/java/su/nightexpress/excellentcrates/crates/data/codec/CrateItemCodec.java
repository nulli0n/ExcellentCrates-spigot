package su.nightexpress.excellentcrates.crates.data.codec;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.excellentcrates.crates.data.crate.StandardCrateItem;
import su.nightexpress.excellentcrates.util.ItemHelper;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;
import su.nightexpress.nightcore.integration.item.AdaptedItem;
import su.nightexpress.nightcore.integration.item.codec.AdaptedItemCodec;

@NullMarked
public class CrateItemCodec implements ConfigCodec<StandardCrateItem> {

    public static final CrateItemCodec INSTANCE = new CrateItemCodec();

    private static final Logger LOGGER = LoggerFactory.getLogger(CrateItemCodec.class);

    @Override
    public StandardCrateItem read(FileConfig config, String path) throws CodecReadException {
        AdaptedItem item = config.get(path + ".item", AdaptedItemCodec.INSTANCE);
        if (item == null) {
            LOGGER.error("Missing item data in '{}'", config.getPath());
            item = ItemHelper.bukkit(new ItemStack(Material.CHEST));
        }

        boolean itemStackable = config.getBoolean(path + ".item_stackable", true);
        boolean useDisplay = config.getOrSet(path + ".use_display", ConfigCodecs.BOOLEAN, true);

        return new StandardCrateItem(item, itemStackable, useDisplay);
    }

    @Override
    public void write(FileConfig config, String path, StandardCrateItem value) {
        config.set(path + ".item", AdaptedItemCodec.INSTANCE, value.getItem());
        config.set(path + ".item_stackable", ConfigCodecs.BOOLEAN, value.isStackable());
        config.set(path + ".use_display", ConfigCodecs.BOOLEAN, value.isUseDisplay());
    }
}
