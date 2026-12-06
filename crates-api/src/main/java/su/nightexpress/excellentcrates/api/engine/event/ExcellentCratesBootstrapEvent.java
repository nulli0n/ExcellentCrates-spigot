package su.nightexpress.excellentcrates.api.engine.event;

import org.bukkit.event.Event;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.ServiceRegistry;

@NullMarked
public abstract class ExcellentCratesBootstrapEvent extends Event {

    protected final ServiceRegistry services;

    public ExcellentCratesBootstrapEvent(ServiceRegistry services) {
        super();
        this.services = services;
    }

    /**
     * Gets the service registry associated with this bootstrap event.<br>
     * <b>It is illegal to cache the service registry reference.</b>
     *
     * @return the service registry
     */
    public ServiceRegistry getServices() {
        return services;
    }
}
