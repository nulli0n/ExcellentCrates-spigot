package su.nightexpress.excellentcrates.crates.hologram;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePositionRegistry;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramRenderer;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholders;
import su.nightexpress.excellentcrates.crates.hologram.instance.HologramInstance;
import su.nightexpress.excellentcrates.crates.hologram.instance.HologramInstanceManager;

@NullMarked
public class HologramDisplayService {

    private final HologramRenderer<?>     renderer;
    private final CratePositionRegistry   cratePositions;
    private final CratePlaceholders       cratePlaceholders;
    private final HologramInstanceManager instanceManager;

    public HologramDisplayService(HologramRenderer<?> renderer,
                                  CratePositionRegistry cratePositions,
                                  CratePlaceholders cratePlaceholders,
                                  HologramInstanceManager instanceManager) {
        this.renderer = renderer;
        this.cratePositions = cratePositions;
        this.cratePlaceholders = cratePlaceholders;
        this.instanceManager = instanceManager;
    }

    public void createHologram(Crate crate) {
        this.cratePositions.getCratePositions(crate.id()).forEach(position -> {
            HologramInstance instance = new HologramInstance(crate, position, renderer, cratePlaceholders);
            this.instanceManager.registerInstance(position, instance);
        });
    }

    public void destroyHologram(Crate crate) {
        this.cratePositions.getCratePositions(crate.id()).forEach(position -> {
            HologramInstance instance = this.instanceManager.unregisterInstance(position);
            if (instance != null) {
                instance.destroy();
            }
        });
    }

    public void rebuildHologram(Crate crate) {
        this.destroyHologram(crate);
        this.createHologram(crate);
    }

    public void disableFor(Crate crate, Player player) {
        this.setPausedFor(crate, player, true);
    }

    public void enableFor(Crate crate, Player player) {
        this.setPausedFor(crate, player, false);
    }

    private void setPausedFor(Crate crate, Player player, boolean state) {
        this.instanceManager.getPlayerSubscriptions(player.getUniqueId()).forEach(instance -> {
            if (instance.getCrate() == crate) {
                instance.setPaused(player, state);
            }
        });
    }
}
