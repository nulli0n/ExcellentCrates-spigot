package su.nightexpress.excellentcrates.crates.hologram.editor.ui.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.StartupComponent;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.HologramEditorUIController;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.HologramEditorUIKeys;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.menu.HologramOptionsMenu;

@NullMarked
public class HologramEditorMenuRegistrar implements StartupComponent {

    private final CratesPlugin               plugin;
    private final CoreUIService              coreUI;
    private final HologramEditorUIController uiController;


    public HologramEditorMenuRegistrar(CratesPlugin plugin,
                                       CoreUIService coreUI,
                                       HologramEditorUIController uiController) {
        this.plugin = plugin;
        this.coreUI = coreUI;
        this.uiController = uiController;
    }

    @Override
    public void start() {
        HologramOptionsMenu optionsMenu = new HologramOptionsMenu(plugin, uiController);

        optionsMenu.load();

        this.coreUI.registerMenu(HologramEditorUIKeys.MENU_OPTIONS, optionsMenu);
    }
}
