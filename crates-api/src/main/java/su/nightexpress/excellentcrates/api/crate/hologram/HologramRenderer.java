package su.nightexpress.excellentcrates.api.crate.hologram;

import java.util.Collection;

import org.bukkit.World;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.hologram.render.HologramRenderContext;

@NullMarked
public interface HologramRenderer<T extends HologramSettings> {

    HologramType<T> getType();

    default Identifier getTypeId() {
        return this.getType().getId();
    }

    int allocateEntityId(World world);

    void spawnNode(Player viewer, int entityId, HologramRenderContext<T> context);

    void updateNode(Player viewer, int entityId, HologramRenderContext<T> context);

    void destroyNodes(Player viewer, Collection<Integer> entityIds);
}
