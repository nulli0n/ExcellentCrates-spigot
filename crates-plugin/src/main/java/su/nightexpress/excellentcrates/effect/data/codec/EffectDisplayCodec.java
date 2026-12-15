package su.nightexpress.excellentcrates.effect.data.codec;

import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public final class EffectDisplayCodec implements ConfigCodec<EffectDisplay> {

    public static final EffectDisplayCodec INSTANCE = new EffectDisplayCodec();

    private EffectDisplayCodec() {
    }

    @Override
    public EffectDisplay read(FileConfig config, String path) throws CodecReadException {
        String name = config.getOrSet(path + ".name", ConfigCodecs.STRING, "Default Name");
        List<String> description = config.getOrSet(path + ".description", ConfigCodecs.STRING_LIST, List.of());

        return new EffectDisplay(name, description);
    }

    @Override
    public void write(FileConfig config, String path, EffectDisplay value) {
        config.set(path + ".name", ConfigCodecs.STRING, value.name());
        config.set(path + ".description", ConfigCodecs.STRING_LIST, value.description());
    }
}
