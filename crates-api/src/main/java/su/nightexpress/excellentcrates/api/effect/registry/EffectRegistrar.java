package su.nightexpress.excellentcrates.api.effect.registry;

import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.effect.EffectModel;

@NullMarked
@FunctionalInterface
public interface EffectRegistrar {

    <T extends EffectModel> void register(Function<EffectRegistrationContext, EffectRegistration<T>> factory);

}
