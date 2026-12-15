package su.nightexpress.excellentcrates.api.effect;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;

@NullMarked
public record EffectType<T extends EffectModel>(Identifier id, Class<T> type) {

    public static <T extends EffectModel> EffectType<T> of(String id, Class<T> type) {
        return new EffectType<>(new Identifier(id), type);
    }
}
