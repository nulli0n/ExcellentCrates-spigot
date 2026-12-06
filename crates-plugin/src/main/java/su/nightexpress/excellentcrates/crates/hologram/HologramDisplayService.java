package su.nightexpress.excellentcrates.crates.hologram;

import java.util.List;
import java.util.Set;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.jspecify.annotations.NullMarked;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePositionRegistry;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramHandler;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramTextProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramType;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramComponent;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramOffset;
import su.nightexpress.excellentcrates.api.crate.hologram.render.HologramRenderContext;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholders;
import su.nightexpress.excellentcrates.api.crate.registry.CrateRegistry;
import su.nightexpress.nightcore.util.LocationUtil;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public class HologramDisplayService {

    private static final Logger LOGGER = LoggerFactory.getLogger(HologramDisplayService.class);

    private final HologramHandler<?>    provider;
    private final CrateRegistry         crateRegistry;
    private final CratePositionRegistry cratePositionRegistry;
    private final CratePlaceholders     cratePlaceholders;

    public HologramDisplayService(HologramHandler<?> provider,
                                  CrateRegistry crateRegistry,
                                  CratePositionRegistry cratePositionRegistry,
                                  CratePlaceholders cratePlaceholders) {
        this.provider = provider;
        this.crateRegistry = crateRegistry;
        this.cratePositionRegistry = cratePositionRegistry;
        this.cratePlaceholders = cratePlaceholders;
    }

    public void removeAll() {
        this.provider.removeAll();
    }

    public void removeAll(Crate crate) {
        this.provider.remove(crate);
    }

    public void updateHolograms() {
        this.crateRegistry.values().forEach(this::update);
    }

    public void remake(Crate crate) {
        this.removeAll(crate);
        this.update(crate);
    }

    public void update(Crate crate) {
        this.update(crate, this.provider);
    }

    private <T extends HologramSettings> void update(Crate crate, HologramHandler<T> handler) {
        HologramComponent component = crate.getComponentOrNull(CrateComponentKeys.HOLOGRAM);
        if (component == null || !component.isEnabled()) {
            return;
        }

        HologramType<T> type = handler.getType();
        T settings = type.tryCast(component.getSettings());
        if (settings == null) {
            LOGGER.warn("Failed to cast hologram settings for crate '{}'. Expected type: {}",
                crate.id(), type.getClass().getSimpleName());
            return;
        }

        Set<CratePosition> cratePositions = this.cratePositionRegistry.getCratePositions(crate.id());
        if (cratePositions.isEmpty()) return; // Skip if no positions are registered for this crate. The controller will handle the position (un)linking and update the holograms accordingly

        HologramTextProvider textProvider = player -> {
            List<String> text = component.getText();
            PlaceholderContext placeholders = PlaceholderContext.builder()
                .apply(this.cratePlaceholders.allPlaceholders(crate, player))
                .andThen(CommonPlaceholders.forPlaceholderAPI(player))
                .build();

            return placeholders.apply(text);
        };

        HologramOffset offset = component.getOffset();

        cratePositions.forEach(cratePosition -> {
            World world = Bukkit.getWorld(cratePosition.worldKey().bukkit());
            if (world == null) return; // Skip if world is not loaded, the controller will handle the (un)loading of worlds and update the holograms accordingly

            Location blockLocation = cratePosition.position().toLocation(world);
            Location hologramLocation = LocationUtil.setCenter3D(blockLocation)
                .add(offset.getX(), offset.getY(), offset.getZ())
                .addRotation(offset.getPitch(), offset.getYaw());

            HologramRenderContext<T> renderContext = new HologramRenderContext<>(
                crate,
                cratePosition,
                hologramLocation,
                world,
                textProvider,
                settings
            );

            handler.render(renderContext);
        });
    }
}
