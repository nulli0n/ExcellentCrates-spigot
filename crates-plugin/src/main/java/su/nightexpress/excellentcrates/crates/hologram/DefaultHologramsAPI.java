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
    public void createHologram(Crate crate) {
        this.displayService.createHologram(crate);
    }

    @Override
    public void destroyHologram(Crate crate) {
        this.displayService.destroyHologram(crate);
    }

    @Override
    public void rebuildHologram(Crate crate) {
        this.displayService.rebuildHologram(crate);
    }
}
