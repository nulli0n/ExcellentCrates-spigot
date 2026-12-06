package su.nightexpress.engine0.locale;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine.locale.LocaleKey;
import su.nightexpress.engine.locale.LocaleNamespace;
import su.nightexpress.engine.locale.LocaleRegistry;
import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public class LocaleBootstrapSession implements LocaleConsumer {

    private static final String DEFAULT_LANGUAGE = "en_us";
    private static final Logger LOGGER           = LoggerFactory.getLogger(LocaleBootstrapSession.class);

    private final LocaleRegistry          registry;
    private final LocaleLoader            loader;
    private final Path                    localeDir;
    private final Map<String, LocaleFile> files;

    private boolean frozen;

    record LocaleFile(FileConfig yaml, AtomicBoolean modified) {
    }

    public LocaleBootstrapSession(LocaleRegistry registry, LocaleLoader loader, Path localeDir, String language) {
        this.registry = registry;
        this.loader = loader;
        this.localeDir = this.validateDir(localeDir, language);
        this.files = new HashMap<>();
    }

    private Path validateDir(Path localeDir, String language) {
        Path langDir = localeDir.resolve(language);

        if (!Files.exists(langDir)) {
            LOGGER.warn("Locale directory for '{}' does not exist. Falling back to default '{}'.",
                language, DEFAULT_LANGUAGE
            );
            return localeDir.resolve(DEFAULT_LANGUAGE);
        }

        return langDir;
    }

    public void consume(LocaleNamespace namespace) {
        if (this.frozen) {
            throw new IllegalStateException("Locale bootstrap session is already closed");
        }

        List<LocaleKey<?>> newKeys = namespace.getKeys();
        this.registry.registerKeys(newKeys);

        Map<String, List<LocaleKey<?>>> newKeysByFile = newKeys.stream()
            .collect(Collectors.groupingBy(LocaleKey::getFileName));

        newKeysByFile.forEach((fileName, fileKeys) -> {
            LocaleFile config = this.files.computeIfAbsent(fileName, fn -> {
                Path path = this.localeDir.resolve(fn);
                return new LocaleFile(this.loader.open(path), new AtomicBoolean(false));
            });

            LocaleLoader.ReadBatchResult result = this.loader.readKeys(config.yaml(), fileKeys);
            if (result.modified()) {
                config.modified().set(true);
            }

            this.registry.mergeValues(result.values());
        });
    }

    public boolean isFinished() {
        return this.frozen;
    }

    public void finish() {
        if (this.frozen) return;

        this.files.forEach((fileName, localeFile) -> {
            if (localeFile.modified().get()) {
                this.loader.save(localeFile.yaml());
            }
        });
        this.files.clear();

        this.frozen = true;
    }
}
