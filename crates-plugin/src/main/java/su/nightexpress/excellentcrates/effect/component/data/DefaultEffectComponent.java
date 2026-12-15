package su.nightexpress.excellentcrates.effect.component.data;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.crate.EffectComponent;

@NullMarked
public class DefaultEffectComponent implements EffectComponent {

    private boolean              enabled;
    private EffectModel          model;
    private ParticleSpawnOptions spawnOptions;

    public DefaultEffectComponent(boolean enabled, EffectModel model, ParticleSpawnOptions spawnOptions) {
        this.enabled = enabled;
        this.model = model;
        this.spawnOptions = spawnOptions;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public EffectModel getModel() {
        return this.model;
    }

    @Override
    public void setModel(EffectModel visuals) {
        this.model = visuals;
    }

    @Override
    public ParticleSpawnOptions getParticleSpawnOptions() {
        return this.spawnOptions;
    }

    @Override
    public void setParticleSpawnOptions(ParticleSpawnOptions options) {
        this.spawnOptions = options;
    }
}
