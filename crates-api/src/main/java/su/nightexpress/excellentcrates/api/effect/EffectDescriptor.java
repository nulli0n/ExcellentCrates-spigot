package su.nightexpress.excellentcrates.api.effect;

import java.util.Objects;
import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.engine.id.Identifiable;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.effect.editor.EffectEditor;

@NullMarked
public record EffectDescriptor<T extends EffectModel>(EffectType<T> type,
                                                      EffectDisplay defaultDisplay,
                                                      ParticleSpec defaultBaseParticle,
                                                      EffectEditor<T> editor,
                                                      Function<ParticleSpec, T> modelFactory) implements Identifiable {

    @Override
    public Identifier getId() {
        return this.type.id();
    }

    public T createDefault() {
        return this.modelFactory.apply(this.defaultBaseParticle);
    }

    public T createWithBaseParticle(ParticleSpec baseParticle) {
        return this.modelFactory.apply(Objects.requireNonNull(baseParticle));
    }
}