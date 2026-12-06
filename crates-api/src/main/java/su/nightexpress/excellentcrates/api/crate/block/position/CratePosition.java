package su.nightexpress.excellentcrates.api.crate.block.position;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.nightcore.bridge.BukkitKeys;
import su.nightexpress.nightcore.bridge.key.AdaptedKey;
import su.nightexpress.nightcore.util.geodata.pos.ChunkPos;
import su.nightexpress.nightcore.util.geodata.pos.ExactPos;

@NullMarked
public record CratePosition(AdaptedKey worldKey, ExactPos position) {

    public static CratePosition of(Location location) {
        return of(location.getWorld(), ExactPos.from(location));
    }

    public static CratePosition of(Block block) {
        return of(block.getWorld(), ExactPos.from(block));
    }

    public static CratePosition of(World world, ExactPos position) {
        return of(BukkitKeys.getKey(world), position);
    }

    public static CratePosition of(AdaptedKey worldKey, ExactPos position) {
        return new CratePosition(worldKey, position);
    }

    public boolean isWorld(AdaptedKey worldKey) {
        return this.worldKey().equals(worldKey);
    }

    public boolean isChunk(ChunkPos chunkPos) {
        return this.position().toChunkPos().equals(chunkPos);
    }
}
