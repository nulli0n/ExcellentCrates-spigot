package su.nightexpress.excellentcrates.api.engine.event;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.bootstrap.CratesPreBootstrapRegistrar;

@NullMarked
/**
 * Event fired before module registration in ExcellentCrates.
 * Allows inspection or modification of module bootstraps before they are registered.
 * At this point, no modules have been registered in ServiceRegistry yet.
 */
public class ExcellentCratesPreBootstrapEvent extends Event {

    public static final HandlerList HANDLERS = new HandlerList();

    private final CratesPreBootstrapRegistrar registrar;

    public ExcellentCratesPreBootstrapEvent(CratesPreBootstrapRegistrar registrar) {
        super();
        this.registrar = registrar;
    }

    public CratesPreBootstrapRegistrar getRegistrar() {
        return this.registrar;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
