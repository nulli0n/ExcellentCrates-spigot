package su.nightexpress.excellentcrates.api.crate.block.position;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.Crate;

@NullMarked
public interface CratePositionObserver {

    /**
     * Fired immediately after a crate position is registered in the mapper.
     */
    void onPositionAdded(Crate crate, CratePosition position);

    /**
     * Fired immediately after a crate position is removed from the mapper.
     */
    void onPositionRemoved(Crate crate, CratePosition position);
}