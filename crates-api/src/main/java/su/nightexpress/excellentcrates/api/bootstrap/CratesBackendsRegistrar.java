package su.nightexpress.excellentcrates.api.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine1.backend.ModuleBackend;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;

@NullMarked
public interface CratesBackendsRegistrar {

    void registerHologram(Identifier id, ModuleBackend<HologramProvider<?>> provider);
}
