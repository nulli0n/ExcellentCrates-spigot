package su.nightexpress.excellentcrates.api.crate.hologram;

import java.util.Collection;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditor;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.RegisteredHologramEditor;

@NullMarked
@Deprecated
public interface HologramRegistry {

    void clear();

    boolean hasFallback();

    <T extends HologramSettings> void registerProvider(HologramProvider<T> provider, HologramEditor<T> editor);

    <T extends HologramSettings> void registerDefaultProvider(HologramProvider<T> provider, HologramEditor<T> editor);

    <T extends HologramSettings> void registerEditor(HologramType<T> type, HologramEditor<T> editor);

    @Nullable
    RegisteredHologramEditor<?> getEditor(HologramType<?> type);

    @Nullable
    <T extends HologramSettings> HologramProvider<T> getProvider(HologramType<T> type);

    @Nullable
    HologramProvider<?> getProvider(Identifier typeId);

    /**
     * Returns the fallback pricing provider.
     *
     * @return the fallback pricing provider
     * @throws IllegalStateException if no fallback provider is registered
     */
    HologramProvider<?> getFallbackProvider() throws IllegalStateException;

    Collection<HologramProvider<?>> getProviders();

    default HologramProvider<?> getProviderOrFallback(Identifier typeId) {
        HologramProvider<?> provider = this.getProvider(typeId);
        return provider != null ? provider : this.getFallbackProvider();
    }
}
