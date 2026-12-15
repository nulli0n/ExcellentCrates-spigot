package su.nightexpress.excellentcrates.crates.editor.ui;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.id.IdentifierParser;
import su.nightexpress.engine1.action.FeedbackHandler;
import su.nightexpress.engine1.dispatcher.MessageDispatcher;
import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.editor.EditableCrateReference;
import su.nightexpress.excellentcrates.crates.editor.CrateEditorService;
import su.nightexpress.excellentcrates.crates.editor.lang.CrateEditorLang;
import su.nightexpress.excellentcrates.crates.editor.ui.dialog.context.CrateCreationDialogContext;
import su.nightexpress.excellentcrates.crates.editor.ui.dialog.context.CrateDeletionDialogContext;
import su.nightexpress.excellentcrates.crates.editor.ui.menu.context.CrateBrowseMenuContext;
import su.nightexpress.excellentcrates.crates.editor.ui.menu.context.CrateOptionsMenuContext;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;

@NullMarked
public class CrateEditorUIController implements FeedbackHandler {

    private final CrateEditorService         editorService;
    private final CrateEditorUIService       uiService;
    private final MessageDispatcher          dispatcher;
    private final CrateEditorContextProvider contextProvider;

    public CrateEditorUIController(CrateEditorService editorService,
                                   CrateEditorUIService uiService,
                                   MessageDispatcher dispatcher,
                                   CrateEditorContextProvider contextProvider) {
        this.editorService = editorService;
        this.uiService = uiService;
        this.dispatcher = dispatcher;
        this.contextProvider = contextProvider;
    }

    @Override
    public MessageDispatcher getDispatcher() {
        return this.dispatcher;
    }

    public boolean openCrateBrowseMenu(Player player, BackwardNavigator navigator) {
        CrateBrowseMenuContext context = this.contextProvider.crateBrowseMenuContext(navigator);

        return this.handleFeedback(player, this.uiService.openCrateBrowseMenu(player, context));
    }

    public boolean openCrateOptionsMenu(Player player, EditableCrateReference crateRef, BackwardNavigator navigator) {
        CrateOptionsMenuContext context = new CrateOptionsMenuContext(crateRef, navigator);

        return this.handleFeedback(player, this.uiService.openCrateOptionsMenu(player, context));
    }

    public void onBrowseMenuCrateClick(Player player, EditableCrateReference crateRef,
                                       CrateBrowseMenuContext currentContext) {
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        BackwardNavigator navigator = user -> {
            this.openCrateBrowseMenu(player, currentContext.backwardNavigator());
        };

        this.openCrateOptionsMenu(player, crateRef, navigator);
    }

    public boolean onBrowseMenuCreateClick(Player player, Runnable callback) {
        CrateCreationDialogContext context = new CrateCreationDialogContext();

        return this.handleFeedback(player, this.uiService.showCrateCreationDialog(player, context, callback));
    }

    public void onOptionsMenuDeleteClick(Player player, EditableCrateReference crateRef, BackwardNavigator navigator) {
        Runnable onConfirm = () -> {
            Crate freshCrate = crateRef.get();
            if (freshCrate == null) return;

            if (this.handleFeedback(player, this.editorService.deleteCrate(freshCrate))) {
                navigator.moveBack(player);
            }
        };

        CrateDeletionDialogContext context = new CrateDeletionDialogContext(onConfirm);

        this.handleFeedback(player, this.uiService.showCrateDeletionDialog(player, context));
    }

    public void onCreationDialogApply(Player player, String idName) {
        Identifier id = IdentifierParser.parseSanitized(idName).orElse(null);
        if (id == null) {
            this.dispatcher.send(player, CrateEditorLang.CREATION_INVALID_ID, ctx -> ctx
                .with(CommonPlaceholders.GENERIC_VALUE, () -> idName)
            );
            return;
        }

        this.editorService.createCrate(player, id).handleFeedback((locale, ctx) -> {
            this.dispatcher.send(player, locale, ctx);
        });
    }
}
