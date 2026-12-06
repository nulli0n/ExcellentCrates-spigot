package su.nightexpress.excellentcrates.crates.block.position;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

import org.bukkit.Location;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePositionObserver;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePositionRegistry;
import su.nightexpress.nightcore.bridge.key.AdaptedKey;
import su.nightexpress.nightcore.util.geodata.pos.ChunkPos;

@NullMarked
public class DefaultCratePositionRegistry implements CratePositionRegistry {

    private final Map<CratePosition, Crate>           pos2CrateMap;
    private final Map<Identifier, Set<CratePosition>> crate2PosMap;

    private final Map<AdaptedKey, Map<ChunkPos, Set<CratePosition>>> world2Chunk2PosMap;

    private final List<CratePositionObserver> observers;

    public DefaultCratePositionRegistry() {
        this.pos2CrateMap = new ConcurrentHashMap<>();
        this.crate2PosMap = new ConcurrentHashMap<>();
        this.world2Chunk2PosMap = new ConcurrentHashMap<>();
        this.observers = new CopyOnWriteArrayList<>();
    }

    @Override
    public void clear() {
        this.pos2CrateMap.clear();
        this.crate2PosMap.clear();
        this.world2Chunk2PosMap.clear();
    }

    @Override
    public void addObserver(CratePositionObserver observer) {
        this.observers.add(observer);
    }

    @Override
    public void removeObserver(CratePositionObserver observer) {
        this.observers.remove(observer);
    }

    @Override
    public void registerPosition(Crate crate, CratePosition position) {
        this.pos2CrateMap.put(position, crate);

        this.crate2PosMap
            .computeIfAbsent(crate.id(), k -> ConcurrentHashMap.newKeySet())
            .add(position);

        this.world2Chunk2PosMap
            .computeIfAbsent(position.worldKey(), k -> new ConcurrentHashMap<>())
            .computeIfAbsent(position.position().toChunkPos(), k -> ConcurrentHashMap.newKeySet())
            .add(position);

        this.observers.forEach(observer -> observer.onPositionAdded(crate, position));
    }

    @Override
    public void unregisterPositions(Crate crate) {
        Set<CratePosition> positions = Set.copyOf(this.getCratePositions(crate.id()));

        positions.forEach(this::unregisterPosition);

        this.crate2PosMap.remove(crate.id());
    }

    @Override
    public void unregisterPosition(CratePosition position) {
        Crate crate = this.pos2CrateMap.get(position);
        if (crate == null) return;

        this.observers.forEach(observer -> observer.onPositionRemoved(crate, position));

        this.world2Chunk2PosMap.computeIfPresent(position.worldKey(), (key, chunk2PosMap) -> {
            chunk2PosMap.computeIfPresent(position.position().toChunkPos(), (cPos, positions) -> {
                positions.remove(position);
                return positions.isEmpty() ? null : positions;
            });
            return chunk2PosMap.isEmpty() ? null : chunk2PosMap;
        });

        this.crate2PosMap.computeIfPresent(crate.id(), (key, positions) -> {
            positions.remove(position);
            return positions.isEmpty() ? null : positions;
        });

        this.pos2CrateMap.remove(position);
    }

    @Override
    public @Nullable Crate getCrateAt(Location location) {
        return this.getCrateAt(CratePosition.of(location));
    }

    @Override
    public @Nullable Crate getCrateAt(CratePosition cratePosition) {
        return this.pos2CrateMap.get(cratePosition);
    }

    @Override
    public Set<CratePosition> getCratePositions(Identifier crateId) {
        return Collections.unmodifiableSet(this.crate2PosMap.getOrDefault(crateId, Set.of()));
    }

    @Override
    public Map<AdaptedKey, Map<ChunkPos, Set<CratePosition>>> getWorld2Chunk2PosMap() {
        return Collections.unmodifiableMap(this.world2Chunk2PosMap);
    }

    @Override
    public Map<ChunkPos, Set<CratePosition>> getChunk2PosMap(AdaptedKey worldKey) {
        Map<ChunkPos, Set<CratePosition>> map = this.world2Chunk2PosMap.get(worldKey);
        return map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
    }

    @Override
    public Set<CratePosition> getChunkPositions(AdaptedKey worldKey, ChunkPos chunkPos) {
        Map<ChunkPos, Set<CratePosition>> worldMap = this.world2Chunk2PosMap.get(worldKey);
        if (worldMap == null) return Collections.emptySet();

        Set<CratePosition> positions = worldMap.get(chunkPos);
        return positions != null ? Collections.unmodifiableSet(positions) : Collections.emptySet();
    }
}