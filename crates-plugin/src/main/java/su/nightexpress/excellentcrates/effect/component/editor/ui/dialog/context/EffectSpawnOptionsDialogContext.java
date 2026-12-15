package su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.context;

import java.util.function.Consumer;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;

@NullMarked
public record EffectSpawnOptionsDialogContext(ParticleSpawnOptions currentOptions,
                                              Consumer<ParticleSpawnOptions> onSubmit) {

}
