package su.nightexpress.excellentcrates.api.engine.event;

import org.bukkit.event.HandlerList;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.ServiceRegistry;

@NullMarked
/**
 * Event fired after all modules have been registered (1st bootstrap phase completed).
 * At this point, you can access API of the registered modules from ServiceRegistry.
 */
public class ExcellentCratesModulesRegisteredEvent extends ExcellentCratesBootstrapEvent {

    public static final HandlerList HANDLERS = new HandlerList();

    public ExcellentCratesModulesRegisteredEvent(ServiceRegistry services) {
        super(services);
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
