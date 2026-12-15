package su.nightexpress.excellentcrates.effect.data.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine.component.BasePluginComponent;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistry;
import su.nightexpress.excellentcrates.effect.data.codec.EffectDisplayCodec;
import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public class EffectDisplayLoadController extends BasePluginComponent {

    private static final Logger LOGGER = LoggerFactory.getLogger(EffectDisplayLoadController.class);

    private final Path           effectDir;
    private final EffectRegistry effectRegistry;

    public EffectDisplayLoadController(Path effectDir, EffectRegistry effectRegistry) {
        super();
        this.effectDir = effectDir;
        this.effectRegistry = effectRegistry;
    }

    @Override
    protected void onReload() {
        this.shutdown();
        this.start();
    }

    @Override
    protected void onShutdown() {
        this.effectRegistry.clearDisplays();
    }

    @Override
    protected void onStart() {
        this.loadEffectDisplays();
    }

    private void loadEffectDisplays() {
        for (EffectDescriptor<?> descriptor : this.effectRegistry.getDescriptors()) {
            this.loadEffectDisplay(descriptor);
        }
    }

    private <T extends EffectModel> void loadEffectDisplay(EffectDescriptor<T> descriptor) {
        Identifier typeId = descriptor.id();

        Path file = this.effectDir.resolve(typeId.value() + ".yml");
        if (!Files.exists(file)) {
            try {
                Files.createDirectories(file.getParent());
                Files.createFile(file);
            }
            catch (IOException exception) {
                LOGGER.error("Failed to create effect display file: " + file, exception);
                return;
            }
        }

        FileConfig config = FileConfig.load(file);

        EffectDisplay defaultDisplay = descriptor.defaultDisplay();
        EffectDisplay display = config.getOrSet("display", EffectDisplayCodec.INSTANCE, defaultDisplay);

        this.effectRegistry.registerDisplay(typeId, display);

        config.saveChanges();
    }
}
