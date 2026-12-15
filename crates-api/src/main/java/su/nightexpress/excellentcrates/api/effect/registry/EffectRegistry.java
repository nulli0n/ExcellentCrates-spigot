package su.nightexpress.excellentcrates.api.effect.registry;

import java.util.Optional;
import java.util.Set;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;

@NullMarked
public interface EffectRegistry {

    boolean hasDefaultDescriptor();

    void clear();

    void clearDescriptors();

    void clearDisplays();

    void registerDescriptor(EffectDescriptor<?> descriptor);

    void registerDefaultDescriptor(EffectDescriptor<?> descriptor);

    void registerDisplay(Identifier typeId, EffectDisplay display);

    @Nullable
    EffectDescriptor<?> getDescriptor(Identifier id);

    @Nullable
    EffectDisplay getDisplay(Identifier typeId);

    EffectDisplay getDisplayOrDefault(EffectDescriptor<?> descriptor);

    Optional<EffectDescriptor<?>> findDefaultDescriptor();

    Set<EffectDescriptor<?>> getDescriptors();
}
