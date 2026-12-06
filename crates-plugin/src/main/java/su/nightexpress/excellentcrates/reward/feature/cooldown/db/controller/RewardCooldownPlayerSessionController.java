package su.nightexpress.excellentcrates.reward.feature.cooldown.db.controller;

import java.util.UUID;
import java.util.concurrent.CompletionException;

import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.player.AsyncPlayerPreLoginEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine.component.BaseEventController;
import su.nightexpress.engine1.data.cache.CacheStrategy;
import su.nightexpress.excellentcrates.reward.feature.cooldown.db.RewardCooldownCachedDataService;
import su.nightexpress.nightcore.NightCorePlugin;

@NullMarked
public class RewardCooldownPlayerSessionController extends BaseEventController {

    private static final Logger LOGGER = LoggerFactory.getLogger(RewardCooldownPlayerSessionController.class);

    private final RewardCooldownCachedDataService dataService;

    public RewardCooldownPlayerSessionController(NightCorePlugin plugin, RewardCooldownCachedDataService dataService) {
        super(plugin);
        this.dataService = dataService;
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

    @EventHandler(priority = EventPriority.NORMAL)
    public void onLogin(AsyncPlayerPreLoginEvent event) {
        UUID playerId = event.getUniqueId();

        try {
            this.dataService.loadAndCacheAsync(playerId, CacheStrategy.TEMPORARY).join();
        }
        catch (CompletionException exception) {
            LOGGER.error("Failed to load and cache cooldown data for player: " + playerId, exception);
        }
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onJoin(PlayerJoinEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();

        this.dataService.updateCacheStrategy(playerId, CacheStrategy.PERMANENT);
    }

    @EventHandler(priority = EventPriority.NORMAL)
    public void onQuit(PlayerQuitEvent event) {
        UUID playerId = event.getPlayer().getUniqueId();

        this.dataService.updateCacheStrategy(playerId, CacheStrategy.TEMPORARY);
    }
}
