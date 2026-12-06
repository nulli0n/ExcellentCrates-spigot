package su.nightexpress.engine0.configuration.codec;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.id.IdentifierParser;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class PolymorphicCodecRegistry<B> implements ConfigCodec<B> {

    private static final String DEFAULT_TYPE_KEY = "type";

    private final String                              typeKey;
    private final Function<B, Identifier>             typeExtractor;
    private final Map<Identifier, Entry<? extends B>> entries = new HashMap<>();

    private boolean frozen;

    public PolymorphicCodecRegistry(Function<B, Identifier> typeExtractor) {
        this(DEFAULT_TYPE_KEY, typeExtractor);
    }

    public PolymorphicCodecRegistry(String typeKey, Function<B, Identifier> typeExtractor) {
        this.typeKey = typeKey;
        this.typeExtractor = typeExtractor;
    }

    public void freeze() {
        this.frozen = true;
    }

    public <T extends B> void register(Identifier id, Class<T> type, ConfigCodec<T> codec) {
        if (this.frozen) {
            throw new IllegalStateException("Cannot register codec, registry is frozen");
        }
        if (this.entries.containsKey(id)) {
            throw new IllegalStateException("Codec already registered for type: " + id);
        }
        this.entries.put(id, new Entry<>(type, codec));
    }

    @Override
    public B read(FileConfig config, String path) throws CodecReadException {
        String rawType = config.getString(path + "." + this.typeKey);
        if (rawType == null) {
            throw new CodecReadException("Missing type key: " + this.typeKey + " at path: " + path);
        }

        Identifier typeId = IdentifierParser.parse(rawType).orElse(null);
        if (typeId == null) {
            throw new CodecReadException("Invalid type identifier: " + rawType + " at path: " + path);
        }

        Entry<? extends B> entry = this.entries.get(typeId);
        if (entry == null) {
            throw new CodecReadException("No codec registered for type: " + typeId + " at path: " + path);
        }

        return entry.read(config, path);
    }

    @Override
    public void write(FileConfig config, String path, @NonNull B value) {
        Identifier typeId = this.typeExtractor.apply(value);
        Entry<?> entry = this.entries.get(typeId);
        if (entry == null) {
            throw new IllegalStateException("No codec registered for type: " + typeId);
        }

        // Purge the existing section to avoid leftover keys from a previous type
        config.set(path, null);
        config.set(path + "." + this.typeKey, typeId.value());
        entry.write(config, path, value);
    }

    private record Entry<T>(Class<T> type, ConfigCodec<T> codec) {

        T read(FileConfig config, String path) throws CodecReadException {
            return config.get(path, this.codec);
        }

        void write(FileConfig config, String path, Object value) {
            config.set(path, this.codec, this.type.cast(value));
        }
    }
}
