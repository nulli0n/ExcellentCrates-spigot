package su.nightexpress.excellentcrates.api.crate.hologram;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.Crate;

@NullMarked
public interface HologramsAPI {

    void createHologram(Crate crate);

    void destroyHologram(Crate crate);

    void rebuildHologram(Crate crate);
}
