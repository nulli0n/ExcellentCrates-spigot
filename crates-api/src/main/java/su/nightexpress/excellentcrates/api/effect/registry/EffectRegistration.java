package su.nightexpress.excellentcrates.api.effect.registry;

import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.excellentcrates.api.effect.EffectDisplay;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.EffectType;
import su.nightexpress.excellentcrates.api.effect.codec.EffectCustomCodec;
import su.nightexpress.excellentcrates.api.effect.editor.EffectEditor;

@NullMarked
public record EffectRegistration<T extends EffectModel>(EffectType<T> type,
                                                        EffectDisplay defaultDisplay,
                                                        ParticleSpec defaultBaseParticle,
                                                        Function<ParticleSpec, T> modelFactory,
                                                        EffectEditor<T> editor,
                                                        EffectCustomCodec<T> customCodec) {
}