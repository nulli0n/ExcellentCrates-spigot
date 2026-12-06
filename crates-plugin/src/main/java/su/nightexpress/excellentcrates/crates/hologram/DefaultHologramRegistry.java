package su.nightexpress.excellentcrates.crates.hologram;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramRegistry;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramType;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditor;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.RegisteredHologramEditor;

@NullMarked
public class DefaultHologramRegistry implements HologramRegistry {

    private final Map<Identifier, HologramProvider<?>>         providers;
    private final Map<Identifier, RegisteredHologramEditor<?>> editors;

    @Nullable
    private Identifier fallbackProvider;

    public DefaultHologramRegistry() {
        this.providers = new ConcurrentHashMap<>();
        this.editors = new ConcurrentHashMap<>();
    }

    @Override
    public void clear() {
        this.providers.clear();
        this.editors.clear();
    }

    @Override
    public boolean hasFallback() {
        return this.fallbackProvider != null;
    }

    @Override
    public HologramProvider<?> getFallbackProvider() throws IllegalStateException {
        Identifier id = this.fallbackProvider;
        HologramProvider<?> provider = id == null ? null : this.getProvider(id);
        if (provider == null) {
            throw new IllegalStateException("No fallback provider registered");
        }
        return provider;
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T extends HologramSettings> @Nullable HologramProvider<T> getProvider(HologramType<T> type) {
        HologramProvider<T> provider = (HologramProvider<T>) this.getProvider(type.id());
        return provider;
    }

    @Override
    public @Nullable HologramProvider<?> getProvider(Identifier typeId) {
        return this.providers.get(typeId);
    }

    @Override
    public Collection<HologramProvider<?>> getProviders() {
        return Collections.unmodifiableCollection(this.providers.values());
    }

    @Override
    public <T extends HologramSettings> void registerProvider(HologramProvider<T> provider, HologramEditor<T> editor) {
        this.registerProvider(provider, editor, false);
    }

    @Override
    public <T extends HologramSettings> void registerDefaultProvider(HologramProvider<T> provider,
                                                                     HologramEditor<T> editor) {
        this.registerProvider(provider, editor, true);
    }

    private <T extends HologramSettings> void registerProvider(HologramProvider<T> provider, HologramEditor<T> editor,
                                                               boolean isDefault) {
        this.providers.put(provider.getTypeId(), provider);
        this.registerEditor(provider.getType(), editor);
        if (isDefault) {
            this.fallbackProvider = provider.getTypeId();
        }
    }

    @Override
    public <T extends HologramSettings> void registerEditor(HologramType<T> type, HologramEditor<T> editor) {
        this.editors.put(type.id(), new RegisteredHologramEditor<>(type, editor));
    }

    @Override
    public @Nullable RegisteredHologramEditor<?> getEditor(HologramType<?> type) {
        return this.editors.get(type.id());
    }
}
