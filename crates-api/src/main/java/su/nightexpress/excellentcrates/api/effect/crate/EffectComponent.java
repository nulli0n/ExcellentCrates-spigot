package su.nightexpress.excellentcrates.api.effect.crate;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponent;
import su.nightexpress.excellentcrates.api.effect.EffectModel;

@NullMarked
public interface EffectComponent extends CrateComponent {

    boolean isEnabled();

    void setEnabled(boolean enabled);

    EffectModel getModel();

    void setModel(EffectModel model);

    ParticleSpawnOptions getParticleSpawnOptions();

    void setParticleSpawnOptions(ParticleSpawnOptions options);
}
