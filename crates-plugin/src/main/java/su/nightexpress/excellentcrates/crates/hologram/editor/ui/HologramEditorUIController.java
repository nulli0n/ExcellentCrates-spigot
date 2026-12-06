package su.nightexpress.excellentcrates.crates.hologram.editor.ui;

import java.util.List;
import java.util.function.Consumer;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessageDispatcher;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramType;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramComponent;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramOffset;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditor;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditorContext;
import su.nightexpress.excellentcrates.api.crate.registry.CrateReference;
import su.nightexpress.excellentcrates.crates.hologram.editor.HologramEditorService;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog.context.HologramOffsetDialogContext;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.dialog.context.HologramTextDialogContext;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.menu.context.HologramOptionsMenuContext;

@NullMarked
public class HologramEditorUIController {

    private static final Logger LOGGER = LoggerFactory.getLogger(HologramEditorUIController.class);

    private final CoreUIService          coreUI;
    private final CrateMessageDispatcher dispatcher;
    private final HologramEditorService  editorService;
    private final HologramProvider<?>    hologramProvider;

    public HologramEditorUIController(CoreUIService coreUI,
                                      HologramEditorService editorService,
                                      CrateMessageDispatcher dispatcher,
                                      HologramProvider<?> hologramEditor) {
        this.coreUI = coreUI;
        this.editorService = editorService;
        this.dispatcher = dispatcher;
        this.hologramProvider = hologramEditor;
    }

    public <T extends HologramSettings> void openHologramSettingsEditor(Player player,
                                                                        CrateReference crateRef,
                                                                        HologramProvider<T> provider,
                                                                        Consumer<HologramSettings> onSubmit) {
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        HologramComponent component = crate.getComponentOrNull(CrateComponentKeys.HOLOGRAM);
        if (component == null) {
            player.closeInventory();
            return;
        }

        HologramSettings currentSettings = component.getSettings();
        HologramType<T> type = provider.getType();
        HologramEditor<T> registeredEditor = provider.getEditor();

        T settings = type.tryCast(currentSettings);
        if (settings == null) {
            settings = provider.createDefault();
            LOGGER.info("No existing hologram settings found for crate {}, creating default settings.", crateRef.id());
        }

        HologramEditorContext<T> editorContext = new HologramEditorContext<>(crateRef, settings);

        ActionResult openResult = registeredEditor.openEditor(player, editorContext, onSubmit);
        this.dispatcher.handleFeedback(player, crate, openResult);
    }

    public void onExtensionClick(Player player, Crate crate, CrateReference crateRef, BackwardNavigator navigator) {
        HologramOptionsMenuContext context = new HologramOptionsMenuContext(crateRef, navigator);

        ActionResult openMenuResult = this.coreUI.openMenu(player, HologramEditorUIKeys.MENU_OPTIONS, context);

        this.dispatcher.handleFeedback(player, crate, openMenuResult);
    }

    public void onHologramOptionsStateClick(Player player, HologramOptionsMenuContext context, boolean newState) {
        CrateReference crateRef = context.crateRef();
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        // Feedback is handled by the editor hook, so we don't need to handle it here.
        ActionResult result = this.editorService.setHologramEnabled(crate, newState);
        this.dispatcher.handleFeedback(player, crate, result);
    }

    public void handleTextClick(Player player, HologramOptionsMenuContext context,
                                List<String> currentText,
                                Runnable refreshUI) {
        CrateReference crateRef = context.crateRef();
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        Consumer<List<String>> onSubmit = (newText) -> {
            Crate freshCrate = crateRef.get();
            if (freshCrate == null) {
                player.closeInventory();
                return;
            }

            ActionResult result = this.editorService.setHologramText(freshCrate, newText);
            this.dispatcher.handleFeedback(player, freshCrate, result);
            refreshUI.run();
        };

        HologramTextDialogContext dialogContext = new HologramTextDialogContext(currentText, onSubmit);

        ActionResult openResult = this.coreUI.showDialog(
            player, HologramEditorUIKeys.DIALOG_HOLOGRAM_TEXT, dialogContext, null
        );

        this.dispatcher.handleFeedback(player, crate, openResult);
    }

    public void handleOffsetClick(Player player, HologramOptionsMenuContext context,
                                  HologramOffset currentOffset,
                                  Runnable refreshUI) {
        CrateReference crateRef = context.crateRef();
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        Consumer<HologramOffset> onSubmit = (newOffset) -> {
            Crate freshCrate = crateRef.get();
            if (freshCrate == null) {
                player.closeInventory();
                return;
            }

            ActionResult result = this.editorService.setHologramOffset(freshCrate, newOffset);
            this.dispatcher.handleFeedback(player, freshCrate, result);
            refreshUI.run();
        };

        HologramOffsetDialogContext dialogContext = new HologramOffsetDialogContext(currentOffset, onSubmit);

        ActionResult openResult = this.coreUI.showDialog(
            player, HologramEditorUIKeys.DIALOG_HOLOGRAM_OFFSET, dialogContext, null
        );

        this.dispatcher.handleFeedback(player, crate, openResult);
    }

    public void handleSettingsClick(Player player, HologramOptionsMenuContext context) {
        CrateReference crateRef = context.crateRef();

        Consumer<HologramSettings> onSubmit = updatedSettings -> {
            Crate freshCrate = crateRef.get();
            if (freshCrate == null) {
                player.closeInventory();
                return;
            }

            ActionResult result = this.editorService.setHologramSettings(freshCrate, updatedSettings);
            this.dispatcher.handleFeedback(player, freshCrate, result);
        };

        this.openHologramSettingsEditor(player, crateRef, this.hologramProvider, onSubmit);
    }
}
