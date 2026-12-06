package su.nightexpress.excellentcrates.api.engine.event;

import org.bukkit.event.HandlerList;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.ServiceRegistry;

@NullMarked
/**
 * Event fired after all modules have been resolved (2nd bootstrap phase completed).
 * At this point, all modules have built their component tree and are injected into {@link #getCore()} ComponentBundle.
 */
public class ExcellentCratesModulesResolvedEvent extends ExcellentCratesBootstrapEvent {

    public static final HandlerList HANDLERS = new HandlerList();

    public ExcellentCratesModulesResolvedEvent(ServiceRegistry services) {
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
