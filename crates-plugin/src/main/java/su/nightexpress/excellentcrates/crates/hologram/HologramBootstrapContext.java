package su.nightexpress.excellentcrates.crates.hologram;

import java.nio.file.Path;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bootstrap.context.NamedBootstrapContext;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePositionRegistry;
import su.nightexpress.excellentcrates.api.crate.data.CrateDirtyTracker;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessageDispatcher;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramRenderer;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramsAPI;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholders;
import su.nightexpress.excellentcrates.core.settings.SettingsController;
import su.nightexpress.excellentcrates.core.settings.SettingsProvider;
import su.nightexpress.excellentcrates.crates.hologram.block.HologramPositionObserver;
import su.nightexpress.excellentcrates.crates.hologram.component.codec.HologramComponentCodec;
import su.nightexpress.excellentcrates.crates.hologram.component.extension.HologramComponentExtension;
import su.nightexpress.excellentcrates.crates.hologram.editor.HologramEditorService;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.HologramEditorUIController;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.controller.HologramEditorDialogRegistrar;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.controller.HologramEditorMenuRegistrar;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.extension.HologramEditorExtension;
import su.nightexpress.excellentcrates.crates.hologram.instance.HologramInstanceManager;
import su.nightexpress.excellentcrates.crates.hologram.instance.HologramVisibilityCalculator;
import su.nightexpress.excellentcrates.crates.hologram.instance.controller.HologramInstanceCleanupController;
import su.nightexpress.excellentcrates.crates.hologram.instance.controller.HologramInstanceTickController;
import su.nightexpress.excellentcrates.crates.hologram.lang.HologramsLang;
import su.nightexpress.excellentcrates.crates.hologram.pipeline.HologramPipelineExecutor;
import su.nightexpress.excellentcrates.crates.hologram.pipeline.HologramPipelineStage;
import su.nightexpress.excellentcrates.crates.hologram.settings.HologramModuleSettings;

@NullMarked
public final class HologramBootstrapContext extends NamedBootstrapContext {

    private static final Identifier BUNDLE_ID   = new Identifier("crates.holograms");
    private static final String     BUNDLE_NAME = "Holograms";

    private static final String SETTINGS_FILE_NAME = "crates.holograms.yml";

    public final HologramDisplayService displayService;

    private final HologramComponentExtension dataExtension;
    private final HologramEditorExtension    editorExtension;
    private final HologramPipelineStage      pipelineStage;
    private final HologramPipelineExecutor   pipelineExecutor;

    public final HologramsAPI api;

    public HologramBootstrapContext(CratesPlugin plugin,
                                    CoreUIService coreUI,
                                    CrateMessageDispatcher dispatcher,
                                    CrateDirtyTracker dirtyTracker,
                                    CratePlaceholders cratePlaceholders,
                                    CratePositionRegistry cratePositions,
                                    HologramProvider<?> provider) {
        super(BUNDLE_ID, BUNDLE_NAME);
        plugin.injectLang(HologramsLang.class);

        HologramComponentCodec componentCodec = new HologramComponentCodec(provider);

        Path settingsPath = plugin.configPath().resolve(SETTINGS_FILE_NAME);
        SettingsProvider<HologramModuleSettings> settings = new SettingsProvider<HologramModuleSettings>(
            HologramModuleSettings.DEFAULT);

        HologramRenderer<?> handler = provider.getRenderer();

        HologramInstanceManager instanceManager = new HologramInstanceManager();
        HologramVisibilityCalculator visibilityCalculator = new HologramVisibilityCalculator(
            cratePositions, instanceManager
        );

        this.displayService = new HologramDisplayService(handler, cratePositions, cratePlaceholders, instanceManager);

        HologramEditorService editorService = new HologramEditorService(dirtyTracker, displayService);

        HologramEditorUIController uiController = new HologramEditorUIController(
            coreUI, editorService, dispatcher, provider
        );

        cratePositions.addObserver(new HologramPositionObserver(displayService));

        this.dataExtension = new HologramComponentExtension(componentCodec, provider, displayService);
        this.editorExtension = new HologramEditorExtension(uiController);
        this.pipelineStage = new HologramPipelineStage(displayService);
        this.pipelineExecutor = new HologramPipelineExecutor(displayService);

        this.api = new DefaultHologramsAPI(displayService);

        this.addComponent(new HologramEditorDialogRegistrar(coreUI));
        this.addComponent(new HologramEditorMenuRegistrar(plugin, coreUI, uiController));

        this.addComponent(new SettingsController<>(settingsPath, HologramModuleSettings::loadFrom, settings));
        this.addComponent(new HologramInstanceTickController(plugin, settings, visibilityCalculator, instanceManager));
        this.addComponent(new HologramInstanceCleanupController(plugin, instanceManager));
    }

    public HologramComponentExtension getDataExtension() {
        return this.dataExtension;
    }

    public HologramEditorExtension getEditorExtension() {
        return this.editorExtension;
    }

    public HologramPipelineStage getPipelineStage() {
        return this.pipelineStage;
    }

    public HologramPipelineExecutor getPipelineExecutor() {
        return this.pipelineExecutor;
    }
}
