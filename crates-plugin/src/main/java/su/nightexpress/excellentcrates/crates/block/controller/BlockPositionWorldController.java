package su.nightexpress.excellentcrates.crates.block.controller;

import java.util.Set;
import java.util.stream.Collectors;

import org.bukkit.World;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.world.WorldLoadEvent;
import org.bukkit.event.world.WorldUnloadEvent;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseEventController;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.block.crate.BlockComponent;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePositionRegistry;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.registry.CrateRegistry;
import su.nightexpress.nightcore.bridge.BukkitKeys;
import su.nightexpress.nightcore.bridge.key.AdaptedKey;

@NullMarked
public class BlockPositionWorldController extends BaseEventController {

    private final CrateRegistry         crateRegistry;
    private final CratePositionRegistry positionRegistry;

    public BlockPositionWorldController(CratesPlugin plugin,
                                        CrateRegistry crateRegistry,
                                        CratePositionRegistry positionRegistry) {
        super(plugin);
        this.crateRegistry = crateRegistry;
        this.positionRegistry = positionRegistry;
    }

    @Override
    protected void onControllerReload() {
        // At this moment, the data service already reloaded all crates.
        // Clean up registry to avoid stale crate positions before re-registering them.
        this.positionRegistry.clear();

        // Re-register all crate positions in all loaded worlds after clearing the registry
        this.registerCratePositionsInAllWorlds();
    }

    @Override
    protected void onControllerShutdown() {
        this.positionRegistry.clear();
    }

    @Override
    protected void onControllerStart() {
        this.registerCratePositionsInAllWorlds();
    }

    private void registerCratePositionsInAllWorlds() {
        this.plugin.getServer().getWorlds().forEach(this::registerCratePositionsInWorld);
    }

    private Set<CratePosition> resolveCratePositions(Crate crate, AdaptedKey worldKey) {
        BlockComponent component = crate.getComponentOrNull(CrateComponentKeys.BLOCK);
        if (component == null) return Set.of();

        return component.getBlockPositions(worldKey)
            .stream()
            .map(pos -> CratePosition.of(worldKey, pos))
            .collect(Collectors.toSet());
    }

    private void registerCratePositionsInWorld(World world) {
        AdaptedKey worldKey = BukkitKeys.getKey(world);

        this.crateRegistry.values().forEach(crate -> {
            this.resolveCratePositions(crate, worldKey).forEach(pos -> {
                this.positionRegistry.registerPosition(crate, pos);
            });
        });
    }

    private void unregisterCratePositionsInWorld(World world) {
        AdaptedKey worldKey = BukkitKeys.getKey(world);

        this.crateRegistry.values().forEach(crate -> {
            this.resolveCratePositions(crate, worldKey).forEach(pos -> {
                this.positionRegistry.unregisterPosition(pos);
            });
        });
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onWorldLoad(WorldLoadEvent event) {
        World world = event.getWorld();

        this.registerCratePositionsInWorld(world);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onWorldUnload(WorldUnloadEvent event) {
        World world = event.getWorld();

        this.unregisterCratePositionsInWorld(world);
    }
}
