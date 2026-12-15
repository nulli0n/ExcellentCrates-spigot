package su.nightexpress.excellentcrates.core.effect;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.EffectType;

@NullMarked
public abstract class BaseEffectModel implements EffectModel {

    protected final Identifier typeId;
    protected ParticleSpec     baseParticle;

    public BaseEffectModel(EffectType<?> type, ParticleSpec baseParticle) {
        this.typeId = type.id();
        this.baseParticle = baseParticle;
    }

    @Override
    public Identifier getTypeId() {
        return this.typeId;
    }

    @Override
    public ParticleSpec getBaseParticle() {
        return this.baseParticle;
    }

    @Override
    public void setBaseParticle(ParticleSpec particle) {
        this.baseParticle = particle;
    }
}
