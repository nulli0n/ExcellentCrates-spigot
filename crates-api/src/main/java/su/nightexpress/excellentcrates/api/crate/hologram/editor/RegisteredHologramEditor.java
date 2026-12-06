package su.nightexpress.excellentcrates.api.crate.hologram.editor;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramType;

@NullMarked
@Deprecated
public record RegisteredHologramEditor<T extends HologramSettings>(HologramType<T> type, HologramEditor<T> editor) {

}
