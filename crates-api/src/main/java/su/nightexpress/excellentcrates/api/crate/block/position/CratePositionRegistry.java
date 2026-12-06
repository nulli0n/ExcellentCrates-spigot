package su.nightexpress.excellentcrates.api.crate.block.position;

import java.util.Map;
import java.util.Set;

import org.bukkit.Location;
import org.bukkit.World;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.nightcore.bridge.BukkitKeys;
import su.nightexpress.nightcore.bridge.key.AdaptedKey;
import su.nightexpress.nightcore.util.geodata.pos.ChunkPos;

@NullMarked
public interface CratePositionRegistry {

    void clear();

    void addObserver(CratePositionObserver observer);

    void removeObserver(CratePositionObserver observer);

    void registerPosition(Crate crateId, CratePosition position);

    void unregisterPosition(CratePosition position);

    void unregisterPositions(Crate crate);

    @Nullable
    Crate getCrateAt(Location location);

    @Nullable
    Crate getCrateAt(CratePosition cratePosition);

    Set<CratePosition> getCratePositions(Identifier crateId);

    Map<AdaptedKey, Map<ChunkPos, Set<CratePosition>>> getWorld2Chunk2PosMap();

    default Map<ChunkPos, Set<CratePosition>> getChunk2PosMap(World world) {
        return this.getChunk2PosMap(BukkitKeys.getKey(world));
    }

    Map<ChunkPos, Set<CratePosition>> getChunk2PosMap(AdaptedKey worldKey);

    default Set<CratePosition> getChunkPositions(World world, ChunkPos chunkPos) {
        return this.getChunkPositions(BukkitKeys.getKey(world), chunkPos);
    }

    Set<CratePosition> getChunkPositions(AdaptedKey worldKey, ChunkPos chunkPos);
}
