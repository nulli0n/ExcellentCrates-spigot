package su.nightexpress.excellentcrates.crates.hologram.component.extension;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.data.extension.CrateDataExtension;
import su.nightexpress.excellentcrates.api.crate.data.model.CrateBuilder;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramComponent;
import su.nightexpress.excellentcrates.crates.hologram.HologramDisplayService;
import su.nightexpress.excellentcrates.crates.hologram.component.StandardHologramComponent;
import su.nightexpress.excellentcrates.crates.hologram.component.codec.HologramComponentCodec;
import su.nightexpress.nightcore.config.FileConfig;

@NullMarked
public class HologramComponentExtension implements CrateDataExtension {

    private final HologramComponentCodec codec;
    private final HologramProvider<?>    provider;
    private final HologramDisplayService displayService;

    public HologramComponentExtension(HologramComponentCodec codec,
                                      HologramProvider<?> provider,
                                      HologramDisplayService displayService) {
        this.codec = codec;
        this.provider = provider;
        this.displayService = displayService;
    }

    @Override
    public void onBuild(CrateBuilder builder, Identifier crateId) {
        HologramSettings defSettings = this.provider.createDefault();
        builder.component(CrateComponentKeys.HOLOGRAM, StandardHologramComponent.createDefault(defSettings));
    }

    @Override
    public void onRead(FileConfig config, CrateBuilder builder, Identifier crateId) {
        HologramComponent component = config.getOrSet("hologram",
            this.codec,
            StandardHologramComponent.createDefault(this.provider.createDefault())
        );

        builder.component(CrateComponentKeys.HOLOGRAM, component);
    }

    @Override
    public void onWrite(FileConfig config, Crate crate) {
        HologramComponent component = crate.getComponentOrNull(CrateComponentKeys.HOLOGRAM);
        config.set("hologram", this.codec, component);
    }

    @Override
    public void onCreate(Crate crate) {

    }

    @Override
    public void onDelete(Crate crate) {

    }

    @Override
    public void onLoad(Crate crate) {
        this.displayService.createHologram(crate);
    }

    @Override
    public void onUnload(Crate crate) {
        this.displayService.destroyHologram(crate);
    }
}
