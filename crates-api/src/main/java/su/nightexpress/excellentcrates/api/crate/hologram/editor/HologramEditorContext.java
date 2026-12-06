package su.nightexpress.excellentcrates.api.crate.hologram.editor;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.registry.CrateReference;

@NullMarked
public record HologramEditorContext<T extends HologramSettings>(CrateReference crateRef, T currentSettings) {

}
