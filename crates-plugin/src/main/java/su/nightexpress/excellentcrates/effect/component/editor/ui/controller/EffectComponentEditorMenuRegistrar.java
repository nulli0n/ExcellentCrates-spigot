package su.nightexpress.excellentcrates.effect.component.editor.ui.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.StartupComponent;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.effect.component.editor.ui.EffectEditorUIController;
import su.nightexpress.excellentcrates.effect.component.editor.ui.EffectEditorUIKeys;
import su.nightexpress.excellentcrates.effect.component.editor.ui.menu.EffectEditorMenu;

@NullMarked
public class EffectComponentEditorMenuRegistrar implements StartupComponent {

    private final CratesPlugin             plugin;
    private final CoreUIService            coreUI;
    private final EffectEditorUIController uiController;

    public EffectComponentEditorMenuRegistrar(CratesPlugin plugin,
                                              CoreUIService coreUI,
                                              EffectEditorUIController uiController) {
        this.plugin = plugin;
        this.coreUI = coreUI;
        this.uiController = uiController;
    }

    @Override
    public void start() {
        EffectEditorMenu editorMenu = new EffectEditorMenu(plugin, uiController);

        editorMenu.load();

        this.coreUI.registerMenu(EffectEditorUIKeys.MENU_EDITOR, editorMenu);
    }
}
