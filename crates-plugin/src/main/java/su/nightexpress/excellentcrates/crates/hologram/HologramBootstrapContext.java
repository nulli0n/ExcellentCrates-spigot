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
import su.nightexpress.excellentcrates.api.crate.hologram.HologramHandler;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramsAPI;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholders;
import su.nightexpress.excellentcrates.api.crate.registry.CrateRegistry;
import su.nightexpress.excellentcrates.core.settings.SettingsController;
import su.nightexpress.excellentcrates.core.settings.SettingsProvider;
import su.nightexpress.excellentcrates.crates.hologram.block.HologramPositionObserver;
import su.nightexpress.excellentcrates.crates.hologram.component.codec.HologramComponentCodec;
import su.nightexpress.excellentcrates.crates.hologram.component.extension.HologramComponentExtension;
import su.nightexpress.excellentcrates.crates.hologram.controller.HologramUpdateController;
import su.nightexpress.excellentcrates.crates.hologram.editor.HologramEditorService;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.HologramEditorUIController;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.controller.HologramEditorDialogRegistrar;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.controller.HologramEditorMenuRegistrar;
import su.nightexpress.excellentcrates.crates.hologram.editor.ui.extension.HologramEditorExtension;
import su.nightexpress.excellentcrates.crates.hologram.lang.HologramsLang;
import su.nightexpress.excellentcrates.crates.hologram.pipeline.HologramPipelineExecutor;
import su.nightexpress.excellentcrates.crates.hologram.pipeline.HologramPipelineStage;
import su.nightexpress.excellentcrates.crates.hologram.settings.HologramSettings;
import su.nightexpress.excellentcrates.plugin.bootstrap.CrateCodecs;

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
                                    CrateCodecs codecs,
                                    CrateMessageDispatcher dispatcher,
                                    CrateDirtyTracker dirtyTracker,
                                    CrateRegistry crateRegistry,
                                    CratePlaceholders cratePlaceholders,
                                    CratePositionRegistry blockResolver,
                                    HologramProvider<?> provider) {
        super(BUNDLE_ID, BUNDLE_NAME);
        plugin.injectLang(HologramsLang.class);

        HologramComponentCodec componentCodec = new HologramComponentCodec(codecs.getHologram());

        Path settingsPath = plugin.configPath().resolve(SETTINGS_FILE_NAME);
        SettingsProvider<HologramSettings> settings = new SettingsProvider<HologramSettings>(HologramSettings.DEFAULT);

        HologramHandler<?> handler = provider.getHandler();

        this.displayService = new HologramDisplayService(handler, crateRegistry, blockResolver, cratePlaceholders);

        HologramEditorService editorService = new HologramEditorService(dirtyTracker, displayService);

        HologramEditorUIController uiController = new HologramEditorUIController(
            coreUI, editorService, dispatcher, provider
        );

        blockResolver.addObserver(new HologramPositionObserver(crateRegistry, displayService));

        this.dataExtension = new HologramComponentExtension(componentCodec, provider, displayService);
        this.editorExtension = new HologramEditorExtension(uiController);
        this.pipelineStage = new HologramPipelineStage(handler);
        this.pipelineExecutor = new HologramPipelineExecutor(handler);

        this.api = new DefaultHologramsAPI(displayService);

        this.addComponent(new HologramEditorDialogRegistrar(coreUI));
        this.addComponent(new HologramEditorMenuRegistrar(plugin, coreUI, uiController));

        this.addComponent(new SettingsController<>(settingsPath, HologramSettings::loadFrom, settings));
        this.addComponent(new HologramUpdateController(plugin, displayService, settings));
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
