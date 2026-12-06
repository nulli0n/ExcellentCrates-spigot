package su.nightexpress.excellentcrates.crates.hologram.instance.controller;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseEventController;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.crates.hologram.instance.HologramInstanceManager;

@NullMarked
public class HologramInstanceCleanupController extends BaseEventController {

    private final HologramInstanceManager instanceManager;

    public HologramInstanceCleanupController(CratesPlugin plugin, HologramInstanceManager instanceManager) {
        super(plugin);
        this.instanceManager = instanceManager;
    }

    @Override
    protected void onControllerReload() {

    }

    @Override
    protected void onControllerShutdown() {

    }

    @Override
    protected void onControllerStart() {

    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onPlayerQuit(PlayerQuitEvent event) {
        this.instanceManager.clearPlayerSubscriptions(event.getPlayer());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlayerWorldChange(PlayerChangedWorldEvent event) {
        this.instanceManager.clearPlayerSubscriptions(event.getPlayer());
    }
}
