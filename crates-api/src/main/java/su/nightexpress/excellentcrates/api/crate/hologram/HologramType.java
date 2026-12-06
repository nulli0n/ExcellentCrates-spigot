package su.nightexpress.excellentcrates.api.crate.hologram;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.id.Identifiable;
import su.nightexpress.engine.id.Identifier;

@NullMarked
public record HologramType<T extends HologramSettings>(Identifier id, Class<T> settingsClass) implements Identifiable {

    @Override
    public Identifier getId() {
        return this.id;
    }

    public @Nullable T tryCast(HologramSettings settings) {
        if (this.settingsClass.isInstance(settings)) {
            return this.settingsClass.cast(settings);
        }
        return null;
    }
}
