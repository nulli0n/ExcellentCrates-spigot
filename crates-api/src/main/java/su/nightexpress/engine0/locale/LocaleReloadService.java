package su.nightexpress.engine0.locale;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.locale.LocaleKey;
import su.nightexpress.engine.locale.LocaleRegistry;
import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public class LocaleReloadService implements LocaleReloader {

    private final Path            localeDir;
    private final LocaleRegistry  registry;
    private final LocaleLoader    loader;
    private final BooleanSupplier bootstrapFinished;

    public LocaleReloadService(Path localeDir,
                               LocaleRegistry registry,
                               LocaleLoader ioService,
                               BooleanSupplier bootstrapFinished) {
        this.localeDir = localeDir;
        this.registry = registry;
        this.loader = ioService;
        this.bootstrapFinished = bootstrapFinished;
    }

    @Override
    public void reload() {
        if (!this.bootstrapFinished.getAsBoolean()) {
            throw new IllegalStateException("Cannot reload locale before bootstrap finishes");
        }

        Map<LocaleKey<?>, Object> newValues = new HashMap<>();
        Map<String, List<LocaleKey<?>>> keysByFile = this.registry.getRegisteredKeysByFileName();

        keysByFile.forEach((fileName, fileKeys) -> {
            Path path = this.localeDir.resolve(fileName);
            FileConfig yaml = this.loader.open(path);

            LocaleLoader.ReadBatchResult result = this.loader.readKeys(yaml, fileKeys);
            if (result.modified()) {
                this.loader.save(yaml);
            }

            newValues.putAll(result.values());
        });

        this.registry.replaceValues(newValues);
    }
}
