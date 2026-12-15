package su.nightexpress.excellentcrates.crates.editor;

import java.util.List;
import java.util.function.Function;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.editor.CrateEditHandler;
import su.nightexpress.excellentcrates.api.crate.editor.EditableCrateReference;
import su.nightexpress.excellentcrates.api.crate.registry.CrateReference;
import su.nightexpress.excellentcrates.crates.data.CrateDataService;
import su.nightexpress.excellentcrates.crates.data.crate.StandardCrateDisplay;
import su.nightexpress.excellentcrates.crates.data.crate.StandardCrateItem;
import su.nightexpress.excellentcrates.crates.editor.lang.CrateEditorLang;
import su.nightexpress.excellentcrates.crates.lang.CratesLang;
import su.nightexpress.excellentcrates.util.ItemHelper;
import su.nightexpress.nightcore.integration.item.AdaptedItem;
import su.nightexpress.nightcore.util.StringUtil;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;

@NullMarked
public class CrateEditorService implements CrateEditHandler {

    private final CrateDataService dataService;

    public CrateEditorService(CrateDataService dataService) {
        this.dataService = dataService;
    }

    public EditableCrateReference editable(CrateReference crateRef) {
        return new EditableCrateReference(crateRef, this);
    }

    @Override
    public ActionResult editCrate(CrateReference crateRef, Function<Crate, ActionResult> consumer) {
        Crate crate = crateRef.get();
        if (crate == null) {
            return ActionResult.fail(CratesLang.GENERIC_CRATE_NOT_FOUND, ctx -> ctx
                .with(CommonPlaceholders.GENERIC_VALUE, crateRef.id()::value)
            );
        }

        ActionResult result = consumer.apply(crate);
        if (result.success()) {
            this.dataService.markDirty(crate);
        }

        return result;
    }

    public ActionResult createCrate(Player player, Identifier id) {
        if (this.dataService.hasCrate(id)) {
            return ActionResult.fail(CrateEditorLang.CREATION_DUPLICATED_ID, ctx -> ctx
                .with(CommonPlaceholders.GENERIC_VALUE, id::value)
            );
        }

        this.dataService.createCrate(id, builder -> {
            String name = StringUtil.capitalizeUnderscored(id.value());
            List<String> lore = List.of();
            AdaptedItem item = ItemHelper.bukkit(new ItemStack(Material.CHEST));

            builder.display(new StandardCrateDisplay(name, lore));
            builder.item(new StandardCrateItem(item, true, true));
        });

        return ActionResult.ok(CrateEditorLang.CREATION_SUCCESS, ctx -> ctx
            .with(CommonPlaceholders.GENERIC_VALUE, id::value)
        );
    }

    public ActionResult deleteCrate(Crate crate) {
        if (!this.dataService.deleteCrate(crate)) {
            return ActionResult.fail(CrateEditorLang.DELETION_FAILED, ctx -> ctx
                .with(CommonPlaceholders.GENERIC_VALUE, crate.id()::value)
            );
        }

        return ActionResult.ok(CrateEditorLang.DELETION_SUCCESS, ctx -> ctx
            .with(CommonPlaceholders.GENERIC_VALUE, crate.id()::value)
        );
    }

    public ActionResult modifyByExtension(CrateReference crateRef, Function<Crate, ActionResult> modifier) {
        return this.editCrate(crateRef, crate -> {
            ActionResult result = modifier.apply(crate);
            if (result.success()) {
                this.dataService.markDirty(crate);
            }

            return result;
        });
    }
}
