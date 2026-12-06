package su.nightexpress.excellentcrates.api.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.service.PluginAPI;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public interface CratesCodecsRegistrar extends PluginAPI {

    <T extends HologramSettings> void registerHologram(Identifier id, Class<T> type, ConfigCodec<T> codec);
}
