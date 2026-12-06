package su.nightexpress.excellentcrates.plugin.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine1.backend.BackendRegistry;
import su.nightexpress.engine1.backend.ModuleBackend;
import su.nightexpress.excellentcrates.api.bootstrap.CratesBackendsRegistrar;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;

@NullMarked
public final class CrateBackends implements CratesBackendsRegistrar {

    private final BackendRegistry<HologramProvider<?>> hologram = new BackendRegistry<>();

    public void registerHologram(Identifier id, ModuleBackend<HologramProvider<?>> provider) {
        this.hologram.register(id, provider);
    }

    public BackendRegistry<HologramProvider<?>> hologram() {
        return this.hologram;
    }

    public void freeze() {
        this.hologram.freeze();
    }
}
