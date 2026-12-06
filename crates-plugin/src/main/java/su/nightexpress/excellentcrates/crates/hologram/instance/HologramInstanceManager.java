package su.nightexpress.excellentcrates.crates.hologram.instance;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;

@NullMarked
public class HologramInstanceManager {

    private final Map<CratePosition, HologramInstance> instances;
    private final Map<UUID, Set<HologramInstance>>     playerSubscriptions;

    public HologramInstanceManager() {
        this.instances = new ConcurrentHashMap<>();
        this.playerSubscriptions = new ConcurrentHashMap<>();
    }

    public Set<HologramInstance> getActiveInstances() {
        return Set.copyOf(this.instances.values());
    }

    public @Nullable HologramInstance getInstance(CratePosition position) {
        return this.instances.get(position);
    }

    public void registerInstance(CratePosition position, HologramInstance instance) {
        this.instances.put(position, instance);
    }

    public @Nullable HologramInstance unregisterInstance(CratePosition position) {
        HologramInstance removed = this.instances.remove(position);
        if (removed != null) {
            this.playerSubscriptions.values().forEach(subs -> subs.remove(removed));
        }
        return removed;
    }

    public Set<HologramInstance> getPlayerSubscriptions(UUID playerId) {
        Set<HologramInstance> subs = this.playerSubscriptions.get(playerId);
        return subs != null ? Collections.unmodifiableSet(subs) : Collections.emptySet();
    }

    public void subscribe(Player player, HologramInstance instance) {
        Set<HologramInstance> subs = this.playerSubscriptions
            .computeIfAbsent(player.getUniqueId(), k -> ConcurrentHashMap.newKeySet());
        if (subs.add(instance)) {
            instance.addViewer(player);
        }
    }

    public void unsubscribe(Player player, HologramInstance instance) {
        Set<HologramInstance> subs = this.playerSubscriptions.get(player.getUniqueId());
        if (subs != null && subs.remove(instance)) {
            instance.removeViewer(player);
        }
    }

    public void clearPlayerSubscriptions(Player player) {
        Set<HologramInstance> subs = this.playerSubscriptions.remove(player.getUniqueId());
        if (subs != null) {
            for (HologramInstance instance : subs) {
                instance.removeViewer(player);
            }
        }
    }

    public void clearAll() {
        this.playerSubscriptions.clear();
        this.instances.values().forEach(HologramInstance::destroy);
        this.instances.clear();
    }
}
