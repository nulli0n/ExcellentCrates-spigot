package su.nightexpress.excellentcrates.api.crate.hologram.render;

import org.bukkit.Location;
import org.bukkit.World;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramTextProvider;

@NullMarked
public record HologramRenderContext<T extends HologramSettings>(Crate crate,
                                                                CratePosition position,
                                                                Location location,
                                                                World world,
                                                                HologramTextProvider textProvider,
                                                                T settings) {
}
