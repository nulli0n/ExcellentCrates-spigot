package su.nightexpress.excellentcrates.crates.hologram;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramsAPI;

@NullMarked
public class DefaultHologramsAPI implements HologramsAPI {

    private final HologramDisplayService displayService;

    public DefaultHologramsAPI(HologramDisplayService displayService) {
        this.displayService = displayService;
    }

    @Override
    public void removeAll() {
        this.displayService.removeAll();
    }

    @Override
    public void removeAll(Crate crate) {
        this.displayService.removeAll(crate);
    }

    @Override
    public void updateHolograms() {
        this.displayService.updateHolograms();
    }

    @Override
    public void update(Crate crate) {
        this.displayService.update(crate);
    }
}
