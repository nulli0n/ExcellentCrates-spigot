package su.nightexpress.excellentcrates.crates.hologram.instance;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramRenderer;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramTextProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramType;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramComponent;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramOffset;
import su.nightexpress.excellentcrates.api.crate.hologram.render.HologramRenderContext;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholders;
import su.nightexpress.nightcore.util.LocationUtil;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public class HologramInstance {

    private static final Logger LOGGER = LoggerFactory.getLogger(HologramInstance.class);

    private final Crate               crate;
    private final CratePosition       position;
    private final HologramRenderer<?> renderer;
    private final CratePlaceholders   cratePlaceholders;

    private final Map<UUID, Viewer> viewers = new ConcurrentHashMap<>();

    private @Nullable Integer entityId;

    private static final class Viewer {

        private boolean paused;

        public boolean isPaused() {
            return paused;
        }

        public void setPaused(boolean paused) {
            this.paused = paused;
        }
    }

    public HologramInstance(Crate crate,
                            CratePosition position,
                            HologramRenderer<?> renderer,
                            CratePlaceholders cratePlaceholders) {
        this.crate = crate;
        this.position = position;
        this.renderer = renderer;
        this.cratePlaceholders = cratePlaceholders;
    }

    public Crate getCrate() {
        return this.crate;
    }

    public CratePosition getPosition() {
        return this.position;
    }

    public boolean hasViewers() {
        return !this.viewers.isEmpty();
    }

    public boolean isViewing(Player player) {
        return this.viewers.containsKey(player.getUniqueId());
    }

    private int getOrAllocateId(World world) {
        Integer id = this.entityId;
        if (id == null) {
            id = this.renderer.allocateEntityId(world);
            this.entityId = id;
        }
        return id;
    }

    public Set<Player> resolveViewers() {
        return this.viewers.keySet().stream()
            .map(Bukkit::getPlayer)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());
    }

    public void addViewer(Player player) {
        this.viewers.put(player.getUniqueId(), new Viewer());
        this.createFor(player, this.renderer);
    }

    public void setPaused(Player player, boolean paused) {
        Viewer viewer = this.viewers.get(player.getUniqueId());
        if (viewer == null) return;

        viewer.setPaused(paused);

        if (viewer.isPaused()) {
            this.destroyFor(player);
        }
        else if (this.entityId != null) {
            this.createFor(player, this.renderer);
        }
    }

    private <T extends HologramSettings> Optional<HologramRenderContext<T>> createRenderContext(World world,
                                                                                                HologramRenderer<T> handler) {
        HologramComponent component = crate.getComponentOrNull(CrateComponentKeys.HOLOGRAM);
        if (component == null || !component.isEnabled()) {
            return Optional.empty();
        }

        HologramType<T> type = handler.getType();
        T settings = type.tryCast(component.getSettings());
        if (settings == null) {
            LOGGER.warn("Failed to cast HologramSettings for crate '{}'. Expected type: {}",
                crate.id(), type.getClass().getSimpleName()
            );
            return Optional.empty();
        }

        HologramTextProvider textProvider = player -> {
            List<String> text = component.getText();
            PlaceholderContext placeholders = PlaceholderContext.builder()
                .apply(this.cratePlaceholders.allPlaceholders(crate, player))
                .andThen(CommonPlaceholders.forPlaceholderAPI(player))
                .build();

            return placeholders.apply(text);
        };

        HologramOffset offset = component.getOffset();

        Location blockLocation = position.position().toLocation(world);
        Location hologramLocation = LocationUtil.setCenter3D(blockLocation)
            .add(offset.getX(), offset.getY(), offset.getZ())
            .addRotation(offset.getPitch(), offset.getYaw());

        return Optional.of(new HologramRenderContext<>(
            this.crate,
            this.position,
            hologramLocation,
            world,
            textProvider,
            settings
        ));
    }

    private <T extends HologramSettings> void createFor(Player viewer, HologramRenderer<T> handler) {
        World world = Bukkit.getWorld(position.worldKey().bukkit());
        if (world == null) return;

        HologramRenderContext<T> renderContext = this.createRenderContext(world, handler).orElse(null);
        if (renderContext == null) return;

        int entityId = this.getOrAllocateId(world);
        handler.spawnNode(viewer, entityId, renderContext);
    }

    private <T extends HologramSettings> void updateFor(Player viewer, HologramRenderer<T> handler, int entityId) {
        World world = Bukkit.getWorld(position.worldKey().bukkit());
        if (world == null) return;

        HologramRenderContext<T> renderContext = this.createRenderContext(world, handler).orElse(null);
        if (renderContext == null) return;

        handler.updateNode(viewer, entityId, renderContext);
    }

    public void removeViewer(Player player) {
        if (this.viewers.remove(player.getUniqueId()) != null) {
            this.destroyFor(player);
        }
    }

    public void destroy() {
        this.resolveViewers().forEach(this::removeViewer);
        this.viewers.clear();
    }

    private void destroyFor(Player player) {
        if (this.entityId == null) return;

        this.renderer.destroyNodes(player, Collections.singletonList(this.entityId));
    }

    public void tick() {
        if (this.viewers.isEmpty()) return;

        this.viewers.forEach((playerId, viewer) -> {
            if (viewer.isPaused()) return;

            Player player = Bukkit.getPlayer(playerId);
            if (player == null) return;

            if (this.entityId != null) {
                this.updateFor(player, this.renderer, this.entityId);
            }
        });
    }
}
