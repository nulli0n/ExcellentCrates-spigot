package su.nightexpress.excellentcrates.integration.packetevents;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import com.github.retrooper.packetevents.PacketEvents;
import com.github.retrooper.packetevents.protocol.entity.data.EntityData;
import com.github.retrooper.packetevents.protocol.entity.data.EntityDataTypes;
import com.github.retrooper.packetevents.protocol.entity.type.EntityTypes;
import com.github.retrooper.packetevents.util.Vector3f;
import com.github.retrooper.packetevents.wrapper.PacketWrapper;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerDestroyEntities;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityMetadata;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerSpawnEntity;

import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import net.kyori.adventure.text.Component;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramRenderer;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramTextProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramType;
import su.nightexpress.excellentcrates.api.crate.hologram.render.HologramRenderContext;
import su.nightexpress.excellentcrates.integration.packetevents.settings.PacketHologramSettings;
import su.nightexpress.nightcore.bridge.paper.PaperBridge;
import su.nightexpress.nightcore.util.EntityUtil;
import su.nightexpress.nightcore.util.bridge.Software;
import su.nightexpress.nightcore.util.bridge.wrapper.NightComponent;
import su.nightexpress.nightcore.util.text.night.NightMessage;
import su.nightexpress.nightcore.util.text.night.wrapper.TagWrappers;

@NullMarked
public class PacketHologramRenderer implements HologramRenderer<PacketHologramSettings> {

    @Override
    public HologramType<PacketHologramSettings> getType() {
        return PacketHologramProvider.TYPE;
    }

    @Override
    public int allocateEntityId(World world) {
        return EntityUtil.nextEntityId(world);
    }

    @Override
    public void destroyNodes(Player viewer, Collection<Integer> entityIds) {
        if (entityIds.isEmpty()) return;

        int[] ids = entityIds.stream().mapToInt(Integer::intValue).toArray();
        WrapperPlayServerDestroyEntities packet = new WrapperPlayServerDestroyEntities(ids);
        PacketEvents.getAPI().getPlayerManager().sendPacket(viewer, packet);
    }

    @Override
    public void spawnNode(Player viewer, int entityId, HologramRenderContext<PacketHologramSettings> context) {
        Location location = context.location();

        WrapperPlayServerSpawnEntity spawnPacket = new WrapperPlayServerSpawnEntity(
            entityId,
            UUID.randomUUID(),
            EntityTypes.TEXT_DISPLAY,
            SpigotConversionUtil.fromBukkitLocation(location),
            0F,
            0,
            null
        );

        var channel = PacketEvents.getAPI().getPlayerManager();
        channel.sendPacket(viewer, spawnPacket);

        this.updateNode(viewer, entityId, context);
    }

    @Override
    public void updateNode(Player viewer, int entityId, HologramRenderContext<PacketHologramSettings> context) {
        HologramTextProvider textProvider = context.textProvider();
        PacketHologramSettings settings = context.settings();
        List<String> hologramText = textProvider.getText(viewer);

        String text = String.join(TagWrappers.BR, hologramText);

        PaperBridge bridge = (PaperBridge) Software.get();
        NightComponent component = NightMessage.parse(text);
        Component textComponent = bridge.getTextComponentAdapter().adaptComponent(component);

        float scale = (float) settings.getScale();

        PacketWrapper<?> dataPacket = this.createMetadataPacket(entityId, dataList -> {
            dataList.add(new EntityData<>(12, EntityDataTypes.VECTOR3F, new Vector3f(scale, scale, scale)));
            dataList.add(new EntityData<>(15, EntityDataTypes.BYTE, this.getDisplayBillboard(settings)));
            dataList.add(new EntityData<>(23, EntityDataTypes.ADV_COMPONENT, textComponent));
            dataList.add(new EntityData<>(24, EntityDataTypes.INT, settings.getLineWidth()));
            dataList.add(new EntityData<>(25, EntityDataTypes.INT, this.getBackgroundColor(settings)));
            dataList.add(new EntityData<>(26, EntityDataTypes.BYTE, (byte) settings.getTextOpacity()));
            dataList.add(new EntityData<>(27, EntityDataTypes.BYTE, this.getDisplayTextBitMask(settings)));
        });

        var channel = PacketEvents.getAPI().getPlayerManager();
        channel.sendPacket(viewer, dataPacket);
    }

    private WrapperPlayServerEntityMetadata createMetadataPacket(int entityID,
                                                                 Consumer<List<EntityData<?>>> consumer) {
        List<EntityData<?>> dataList = new ArrayList<>();

        consumer.accept(dataList);

        return new WrapperPlayServerEntityMetadata(entityID, dataList);
    }

    private int getBackgroundColor(PacketHologramSettings settings) {
        Color bgColor = settings.getBackgroundColor();
        int alpha = bgColor.getAlpha();
        int red = bgColor.getRed();
        int green = bgColor.getGreen();
        int blue = bgColor.getBlue();

        return ((alpha & 0xFF) << 24) | ((red & 0xFF) << 16) | ((green & 0xFF) << 8) | (blue & 0xFF);
    }

    private byte getDisplayBillboard(PacketHologramSettings settings) {
        return switch (settings.getBillboard()) {
            case FIXED -> 0;
            case VERTICAL -> 1;
            case HORIZONTAL -> 2;
            case CENTER -> 3;
        };
    }

    private byte getDisplayTextBitMask(PacketHologramSettings settings) {
        boolean shadow = settings.isShadow();
        boolean seeThrough = settings.isSeeThrough();

        return (byte) ((shadow ? 0x01 : 0) | (seeThrough ? 0x02 : 0));
    }
}
