package su.nightexpress.excellentcrates.integration.packetevents.settings;

import org.bukkit.Color;
import org.bukkit.entity.Display.Billboard;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramType;
import su.nightexpress.excellentcrates.integration.packetevents.PacketHologramProvider;

@NullMarked
public class PacketHologramSettings implements HologramSettings {

    private final PacketHologramProvider provider;

    private Billboard billboard       = Billboard.VERTICAL;
    private boolean   shadow          = true;
    private boolean   seeThrough;
    private double    scale           = 0.8;
    private int       lineWidth       = 200;
    private int       textOpacity     = -1;
    private Color     backgroundColor = Color.fromARGB(64, 0, 0, 0);

    public PacketHologramSettings(PacketHologramProvider provider) {
        this.provider = provider;
    }

    @Override
    public HologramProvider<PacketHologramSettings> getProvider() {
        return this.provider;
    }

    @Override
    public HologramType<PacketHologramSettings> getType() {
        return this.provider.getType();
    }

    public Billboard getBillboard() {
        return billboard;
    }

    public void setBillboard(Billboard billboard) {
        this.billboard = billboard;
    }

    public boolean isShadow() {
        return shadow;
    }

    public void setShadow(boolean shadow) {
        this.shadow = shadow;
    }

    public boolean isSeeThrough() {
        return seeThrough;
    }

    public void setSeeThrough(boolean seeThrough) {
        this.seeThrough = seeThrough;
    }

    public double getScale() {
        return scale;
    }

    public void setScale(double scale) {
        this.scale = scale;
    }

    public int getLineWidth() {
        return lineWidth;
    }

    public void setLineWidth(int lineWidth) {
        this.lineWidth = lineWidth;
    }

    public int getTextOpacity() {
        return textOpacity;
    }

    public void setTextOpacity(int textOpacity) {
        this.textOpacity = textOpacity;
    }

    public Color getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(Color backgroundColor) {
        this.backgroundColor = backgroundColor;
    }
}
