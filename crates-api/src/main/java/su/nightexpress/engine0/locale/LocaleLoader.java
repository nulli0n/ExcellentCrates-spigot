package su.nightexpress.engine0.locale;

import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine.locale.LocaleKey;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class LocaleLoader {

    private static final Logger LOGGER = LoggerFactory.getLogger(LocaleLoader.class);

    public record ReadBatchResult(Map<LocaleKey<?>, Object> values, boolean modified) {
    }

    private record ReadOutcome<T>(T value, boolean modified) {
    }

    public FileConfig open(Path filePath) {
        return FileConfig.load(filePath);
    }

    public void save(FileConfig file) {
        file.save();
    }

    public ReadBatchResult readKeys(FileConfig file, Collection<LocaleKey<?>> keys) {
        Map<LocaleKey<?>, Object> resolved = new HashMap<>(keys.size());
        boolean modified = false;

        for (LocaleKey<?> key : keys) {
            ReadOutcome<?> outcome = this.readOrWriteDefault(file, key);
            if (outcome.modified()) {
                modified = true;
            }
            resolved.put(key, outcome.value());
        }

        return new ReadBatchResult(resolved, modified);
    }

    private <T> ReadOutcome<T> readOrWriteDefault(FileConfig file, LocaleKey<T> key) {
        String path = key.getPath();
        if (!file.contains(path)) {
            file.set(path, key.getCodec(), key.getDefaultValue());
            return new ReadOutcome<>(key.getDefaultValue(), true);
        }

        try {
            T value = file.read(path, key.getCodec(), key.getDefaultValue());
            key.setValue(value);
            return new ReadOutcome<>(value, false);
        }
        catch (CodecReadException exception) {
            LOGGER.warn("Failed to read locale key '{}', using default value.", path, exception);
            return new ReadOutcome<>(key.getDefaultValue(), false);
        }
    }
}