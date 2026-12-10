package su.nightexpress.excellentcrates.core.common.limit.codec;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.common.limit.LimitOptions;
import su.nightexpress.excellentcrates.core.common.limit.DefaultLimitOptions;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.configuration.exception.CodecReadException;

@NullMarked
public class LimitOptionsCodec implements ConfigCodec<LimitOptions> {

    public static final LimitOptionsCodec INSTANCE = new LimitOptionsCodec();

    @Override
    public LimitOptions read(FileConfig config, String path) throws CodecReadException {
        boolean enabled = config.getOrSet(path + ".enabled", ConfigCodecs.BOOLEAN, false);
        int amount = config.getOrSet(path + ".amount", ConfigCodecs.INT, 0);

        return new DefaultLimitOptions(enabled, amount);
    }

    @Override
    public void write(FileConfig config, String path, LimitOptions value) {
        config.set(path + ".enabled", value.isEnabled());
        config.set(path + ".amount", value.getAmount());
    }
}
