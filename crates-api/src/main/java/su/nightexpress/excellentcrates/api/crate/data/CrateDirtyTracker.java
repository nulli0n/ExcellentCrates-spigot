package su.nightexpress.excellentcrates.api.crate.data;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.Crate;

@NullMarked
public interface CrateDirtyTracker {

    void markDirty(Crate crate);
}
