package su.nightexpress.excellentcrates.effect.instance;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePosition;
import su.nightexpress.excellentcrates.api.crate.block.position.CratePositionObserver;
import su.nightexpress.excellentcrates.effect.instance.impl.DefaultEffectInstance;

@NullMarked
public class EffectInstancePositionObserver implements CratePositionObserver {

    private final EffectInstanceService instanceService;

    public EffectInstancePositionObserver(EffectInstanceService instanceService) {
        this.instanceService = instanceService;
    }

    @Override
    public void onPositionAdded(Crate crate, CratePosition position) {
        this.instanceService.registerInstance(position, new DefaultEffectInstance(crate, position));
    }

    @Override
    public void onPositionRemoved(Crate crate, CratePosition position) {
        // Remove the effect instance associated with this position
        this.instanceService.unregisterInstance(position);
    }
}
