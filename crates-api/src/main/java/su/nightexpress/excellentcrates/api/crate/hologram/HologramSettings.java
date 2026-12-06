package su.nightexpress.excellentcrates.api.crate.hologram;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;

@NullMarked
public interface HologramSettings {

    HologramProvider<?> getProvider();

    HologramType<?> getType();

    default Identifier getTypeId() {
        return this.getType().getId();
    }
}
