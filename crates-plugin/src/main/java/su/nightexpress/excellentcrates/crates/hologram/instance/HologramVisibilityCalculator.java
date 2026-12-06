package su.nightexpress.excellentcrates.crates.hologram.instance;

import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePositionRegistry;
import su.nightexpress.nightcore.bridge.BukkitKeys;
import su.nightexpress.nightcore.bridge.key.AdaptedKey;
import su.nightexpress.nightcore.util.geodata.GeoUtils;
import su.nightexpress.nightcore.util.geodata.pos.ChunkPos;

@NullMarked
public class HologramVisibilityCalculator {

    private static final double VIEW_DISTANCE_BLOCKS = 32.0;
    private static final double VIEW_DISTANCE_SQ     = VIEW_DISTANCE_BLOCKS * VIEW_DISTANCE_BLOCKS;

    private static final double HIDE_DISTANCE_BLOCKS = 36.0;
    private static final double HIDE_DISTANCE_SQ     = HIDE_DISTANCE_BLOCKS * HIDE_DISTANCE_BLOCKS;

    private static final int CHUNK_SEARCH_RADIUS = (int) Math.ceil(VIEW_DISTANCE_BLOCKS / 16.0);

    private final CratePositionRegistry   positions;
    private final HologramInstanceManager sessioner;

    public record VisibilityDiff(Set<HologramInstance> toShow,
                                 Set<HologramInstance> toHide) {

        public static final VisibilityDiff EMPTY = new VisibilityDiff(Collections.emptySet(), Collections.emptySet());

        public boolean isEmpty() {
            return this.toShow.isEmpty() && this.toHide.isEmpty();
        }
    }

    public HologramVisibilityCalculator(CratePositionRegistry positionRegistry, HologramInstanceManager sessioner) {
        this.positions = positionRegistry;
        this.sessioner = sessioner;
    }

    public VisibilityDiff calculateDiff(Player player) {
        if (!player.isOnline() || player.isDead()) {
            return VisibilityDiff.EMPTY;
        }

        Set<HologramInstance> toHide = this.calculateHideInstances(player);
        Set<HologramInstance> toShow = this.calculateRenderInstances(player);

        if (toShow.isEmpty() && toHide.isEmpty()) {
            return VisibilityDiff.EMPTY;
        }

        return new VisibilityDiff(toShow, toHide);
    }

    private Set<HologramInstance> calculateHideInstances(Player player) {
        Location playerLoc = player.getLocation();
        AdaptedKey worldKey = BukkitKeys.getKey(player.getWorld());

        Set<HologramInstance> toHide = new HashSet<>();
        Set<HologramInstance> currentSubs = this.sessioner.getPlayerSubscriptions(player.getUniqueId());

        for (HologramInstance instance : currentSubs) {
            CratePosition position = instance.getPosition();
            if (!worldKey.equals(position.worldKey()) || this.distanceSquared(playerLoc, position) > HIDE_DISTANCE_SQ) {
                toHide.add(instance);
            }
        }

        return toHide;
    }

    private Set<HologramInstance> calculateRenderInstances(Player player) {
        World world = player.getWorld();

        Map<ChunkPos, Set<CratePosition>> chunkCratePositionsMap = this.positions.getChunk2PosMap(world);
        if (chunkCratePositionsMap.isEmpty()) return Collections.emptySet();

        Location playerLoc = player.getLocation();
        int centerChunkX = GeoUtils.shiftToChunk(playerLoc.getBlockX());
        int centerChunkZ = GeoUtils.shiftToChunk(playerLoc.getBlockZ());

        Set<HologramInstance> toShow = new HashSet<>();
        Set<HologramInstance> currentSubs = this.sessioner.getPlayerSubscriptions(player.getUniqueId());

        for (int dx = -CHUNK_SEARCH_RADIUS; dx <= CHUNK_SEARCH_RADIUS; dx++) {
            for (int dz = -CHUNK_SEARCH_RADIUS; dz <= CHUNK_SEARCH_RADIUS; dz++) {
                ChunkPos chunkPos = new ChunkPos(centerChunkX + dx, centerChunkZ + dz);
                Set<CratePosition> nearbyCratesMap = chunkCratePositionsMap.get(chunkPos);
                if (nearbyCratesMap == null || nearbyCratesMap.isEmpty()) {
                    continue;
                }

                toShow.addAll(this.getNearbyInstances(nearbyCratesMap, playerLoc, currentSubs));
            }
        }

        return toShow;
    }

    private Set<HologramInstance> getNearbyInstances(Set<CratePosition> nearbyCrates, Location playerLoc,
                                                     Set<HologramInstance> currentSubs) {
        Set<HologramInstance> toShow = new HashSet<>();

        for (CratePosition position : nearbyCrates) {
            if (this.distanceSquared(playerLoc, position) <= VIEW_DISTANCE_SQ) {
                HologramInstance instance = this.sessioner.getInstance(position);
                if (instance != null && !currentSubs.contains(instance)) {
                    toShow.add(instance);
                }
            }
        }

        return toShow;
    }

    private double distanceSquared(Location playerLoc, CratePosition position) {
        var pos = position.position();
        double dx = pos.getX() + 0.5 - playerLoc.getX();
        double dy = pos.getY() + 0.5 - playerLoc.getY();
        double dz = pos.getZ() + 0.5 - playerLoc.getZ();
        return (dx * dx) + (dy * dy) + (dz * dz);
    }
}
