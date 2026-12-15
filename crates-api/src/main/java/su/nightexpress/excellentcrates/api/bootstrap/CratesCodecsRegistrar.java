package su.nightexpress.excellentcrates.api.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.service.PluginAPI;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public interface CratesCodecsRegistrar extends PluginAPI {

    <T extends EffectModel> void registerEffect(Identifier id, Class<T> type, ConfigCodec<T> codec);

    ConfigCodec<EffectModel> effect();
}
