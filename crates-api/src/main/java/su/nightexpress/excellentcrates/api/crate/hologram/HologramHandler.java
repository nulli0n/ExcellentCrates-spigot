package su.nightexpress.excellentcrates.api.crate.hologram;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.hologram.render.HologramRenderContext;

@NullMarked
public interface HologramHandler<T extends HologramSettings> {

    HologramType<T> getType();

    default Identifier getTypeId() {
        return this.getType().getId();
    }

    void removeAll();

    void render(HologramRenderContext<T> context);

    void remove(Crate crate);

    void disableFor(Crate crate, Player player);

    void enableFor(Crate crate, Player player);
}
