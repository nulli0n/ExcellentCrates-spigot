package su.nightexpress.excellentcrates.effect.registry;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.excellentcrates.api.effect.registry.EffectRegistry;

@NullMarked
public class DefaultEffectRegistry implements EffectRegistry {

    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultEffectRegistry.class);

    private final Map<Identifier, EffectDescriptor<?>> id2DescriptorMap;
    private final Map<Identifier, EffectDisplay>       id2DisplayMap;

    private @Nullable Identifier defaultDescriptorId;

    public DefaultEffectRegistry() {
        this.id2DescriptorMap = new ConcurrentHashMap<>();
        this.id2DisplayMap = new ConcurrentHashMap<>();
    }

    @Override
    public boolean hasDefaultDescriptor() {
        return this.defaultDescriptorId != null;
    }

    @Override
    public void clear() {
        this.clearDescriptors();
        this.clearDisplays();
    }

    @Override
    public void clearDescriptors() {
        this.id2DescriptorMap.clear();
    }

    @Override
    public void clearDisplays() {
        this.id2DisplayMap.clear();
    }

    @Override
    public void registerDescriptor(EffectDescriptor<?> provider) {
        this.id2DescriptorMap.put(provider.id(), provider);
    }

    @Override
    public void registerDefaultDescriptor(EffectDescriptor<?> provider) {
        this.registerDescriptor(provider);

        if (this.defaultDescriptorId != null) {
            LOGGER.warn("Overriding previous default descriptor with ID: {}", this.defaultDescriptorId);
        }

        this.defaultDescriptorId = provider.id();
        LOGGER.info("Registered default descriptor with ID: {}", provider.id());
    }

    @Override
    public @Nullable EffectDescriptor<?> getDescriptor(Identifier id) {
        return this.id2DescriptorMap.get(id);
    }

    @Override
    public Set<EffectDescriptor<?>> getDescriptors() {
        return Set.copyOf(this.id2DescriptorMap.values());
    }

    @Override
    public void registerDisplay(Identifier typeId, EffectDisplay display) {
        this.id2DisplayMap.put(typeId, display);
    }

    @Override
    public @Nullable EffectDisplay getDisplay(Identifier typeId) {
        return this.id2DisplayMap.get(typeId);
    }

    @Override
    public EffectDisplay getDisplayOrDefault(EffectDescriptor<?> descriptor) {
        return this.id2DisplayMap.getOrDefault(descriptor.id(), descriptor.defaultDisplay());
    }

    @Override
    public Optional<EffectDescriptor<?>> findDefaultDescriptor() {
        if (this.defaultDescriptorId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(this.getDescriptor(this.defaultDescriptorId));
    }
}
