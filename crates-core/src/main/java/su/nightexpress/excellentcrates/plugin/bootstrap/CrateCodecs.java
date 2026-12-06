package su.nightexpress.excellentcrates.plugin.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine0.configuration.codec.PolymorphicCodecRegistry;
import su.nightexpress.excellentcrates.api.bootstrap.CratesCodecsRegistrar;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class CrateCodecs implements CratesCodecsRegistrar {

    private final PolymorphicCodecRegistry<HologramSettings> hologram;

    public CrateCodecs() {
        this.hologram = new PolymorphicCodecRegistry<>(HologramSettings::getTypeId);
    }

    public PolymorphicCodecRegistry<HologramSettings> getHologram() {
        return this.hologram;
    }

    public <T extends HologramSettings> void registerHologram(Identifier id, Class<T> type, ConfigCodec<T> codec) {
        this.hologram.register(id, type, codec);
    }

    public void freeze() {
        this.hologram.freeze();
    }
}
