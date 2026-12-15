package su.nightexpress.excellentcrates.crates.editor.command;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.excellentcrates.api.crate.command.CrateCommand;
import su.nightexpress.excellentcrates.core.crate.permission.CratePerms;
import su.nightexpress.excellentcrates.crates.editor.ui.CrateEditorUIController;
import su.nightexpress.excellentcrates.crates.lang.CratesLang;
import su.nightexpress.nightcore.commands.Commands;
import su.nightexpress.nightcore.commands.context.CommandContext;
import su.nightexpress.nightcore.commands.tree.ExecutableNode;

@NullMarked
public class EditorCrateCommand implements CrateCommand {

    private final CrateEditorUIController uiController;

    public EditorCrateCommand(CrateEditorUIController uiController) {
        this.uiController = uiController;
    }

    @Override
    public ExecutableNode createCommand() {
        return Commands.literal("editor", builder -> builder
            .permission(CratePerms.COMMAND_EDITOR)
            .description(CratesLang.COMMAND_EDITOR_DESCRIPTION)
            .playerOnly()
            .executes((context, arguments) -> this.run(context))
        );
    }

    private boolean run(CommandContext context) {
        Player player = context.getPlayerOrThrow();
        BackwardNavigator navigator = BackwardNavigator.CLOSE_INVENTORY;

        return this.uiController.openCrateBrowseMenu(player, navigator);
    }
}
