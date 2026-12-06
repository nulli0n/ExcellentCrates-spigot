package su.nightexpress.excellentcrates.crates.hologram.block;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePositionObserver;
import su.nightexpress.excellentcrates.crates.hologram.HologramDisplayService;

@NullMarked
public class HologramPositionObserver implements CratePositionObserver {

    private final HologramDisplayService displayService;

    public HologramPositionObserver(HologramDisplayService displayService) {
        this.displayService = displayService;
    }

    @Override
    public void onPositionAdded(Crate crate, CratePosition position) {
        this.displayService.rebuildHologram(crate);
    }

    @Override
    public void onPositionRemoved(Crate crate, CratePosition position) {
        this.displayService.rebuildHologram(crate);
    }
}
