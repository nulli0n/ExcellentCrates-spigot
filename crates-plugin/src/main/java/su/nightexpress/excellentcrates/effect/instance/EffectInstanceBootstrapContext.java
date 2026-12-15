package su.nightexpress.excellentcrates.effect.instance;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bootstrap.context.NamedBootstrapContext;
import su.nightexpress.engine.bukkit.particle.ParticleSpawner;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.effect.instance.controller.EffectInstanceTickController;

@NullMarked
public class EffectInstanceBootstrapContext extends NamedBootstrapContext {

    private static final Identifier ID   = new Identifier("effects.instance");
    private static final String     NAME = "Instance";

    public final EffectInstanceService instanceService;

    private final EffectInstancePositionObserver positionObserver;

    public EffectInstanceBootstrapContext(CratesPlugin plugin,
                                          ParticleSpawner particleSpawner) {
        super(ID, NAME);

        this.instanceService = new EffectInstanceService(particleSpawner);
        this.positionObserver = new EffectInstancePositionObserver(this.instanceService);

        this.addComponent(new EffectInstanceTickController(plugin, instanceService));
    }

    public EffectInstancePositionObserver getPositionObserver() {
        return this.positionObserver;
    }
}
