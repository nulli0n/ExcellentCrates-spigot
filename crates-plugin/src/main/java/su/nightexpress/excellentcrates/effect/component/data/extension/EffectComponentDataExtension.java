package su.nightexpress.excellentcrates.effect.component.data.extension;

import java.util.function.Supplier;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.data.extension.CrateDataExtension;
import su.nightexpress.excellentcrates.api.crate.data.model.CrateBuilder;
import su.nightexpress.excellentcrates.api.effect.crate.EffectComponent;
import su.nightexpress.nightcore.config.FileConfig;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public class EffectComponentDataExtension implements CrateDataExtension {

    private final Supplier<EffectComponent>    defaultComponent;
    private final ConfigCodec<EffectComponent> codec;

    public EffectComponentDataExtension(Supplier<EffectComponent> defaultComponent,
                                        ConfigCodec<EffectComponent> codec) {
        this.defaultComponent = defaultComponent;
        this.codec = codec;
    }

    @Override
    public void onBuild(CrateBuilder builder, Identifier crateId) {
        builder.component(CrateComponentKeys.EFFECT, this.defaultComponent.get());
    }

    @Override
    public void onCreate(Crate crate) {

    }

    @Override
    public void onDelete(Crate crate) {

    }

    @Override
    public void onLoad(Crate crate) {

    }

    @Override
    public void onRead(FileConfig config, CrateBuilder builder, Identifier crateId) {
        EffectComponent component = config.getOrSet("effect",
            this.codec,
            this.defaultComponent.get()
        );

        builder.component(CrateComponentKeys.EFFECT, component);
    }

    @Override
    public void onUnload(Crate crate) {
        // We do not need to do anything special when unloading the effect component,
        // because it relies on the CratePositionObserver, which handles the necessary cleanup automatically.
    }

    @Override
    public void onWrite(FileConfig config, Crate crate) {
        EffectComponent effectComponent = crate.getComponentOrNull(CrateComponentKeys.EFFECT);
        config.set("effect", this.codec, effectComponent);
    }
}
