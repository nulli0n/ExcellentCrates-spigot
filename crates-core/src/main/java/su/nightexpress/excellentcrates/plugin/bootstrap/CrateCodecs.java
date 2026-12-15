package su.nightexpress.excellentcrates.plugin.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.configuration.codec.PolymorphicCodecRegistry;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.bootstrap.CratesCodecsRegistrar;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class CrateCodecs implements CratesCodecsRegistrar {

    private final PolymorphicCodecRegistry<EffectModel> effects;

    public CrateCodecs() {
        this.effects = new PolymorphicCodecRegistry<>(EffectModel::getTypeId);
    }

    @Override
    public <T extends EffectModel> void registerEffect(Identifier id, Class<T> type, ConfigCodec<T> codec) {
        this.effects.register(id, type, codec);
    }

    @Override
    public ConfigCodec<EffectModel> effect() {
        return this.effects;
    }

    public void freeze() {
        this.effects.freeze();
    }
}
