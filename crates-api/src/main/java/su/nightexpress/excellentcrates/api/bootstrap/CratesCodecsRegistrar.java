package su.nightexpress.excellentcrates.api.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface CratesCodecsRegistrar extends PluginAPI {

    //<T extends HologramSettings> void registerHologram(Identifier id, Class<T> type, ConfigCodec<T> codec);
}
