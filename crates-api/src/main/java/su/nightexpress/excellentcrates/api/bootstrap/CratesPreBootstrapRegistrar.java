package su.nightexpress.excellentcrates.api.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.ModuleBootstrap;
import su.nightexpress.engine.service.ServiceRegistry;

@NullMarked
public interface CratesPreBootstrapRegistrar {

    ServiceRegistry services();

    CratesCodecsRegistrar codecs();

    CratesBackendsRegistrar backends();

    void registerModule(ModuleBootstrap module);
}
