package su.nightexpress.engine1.backend;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bootstrap.ModuleBridge;
import su.nightexpress.engine.service.ServiceRegistry;

@NullMarked
@FunctionalInterface
public interface ModuleBackend<H> {

    /**
     * Invoked during Phase 1 (onRegister) for the selected backend specified in the configuration.
     * 
     * Implementations should register their API in the provided ServiceRegistry and defer any lifecycle-related
     * subscriptions to the ModuleBridge.
     * 
     * The returned BuiltBackend instance should encapsulate the backend's handler and any additional components that
     * need to be registered later.
     * 
     * @param services The service registry where the backend should register its API.
     * @param bridge   The module bridge used to defer lifecycle-related subscriptions.
     * @return A BuiltBackend instance encapsulating the backend's handler and any additional components.
     */
    BuiltBackend<H> bootstrap(ServiceRegistry services, ModuleBridge bridge);
}