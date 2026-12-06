package su.nightexpress.excellentcrates.plugin.bootstrap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.ModuleBootstrap;
import su.nightexpress.engine.service.ServiceRegistry;
import su.nightexpress.excellentcrates.api.bootstrap.CratesBackendsRegistrar;
import su.nightexpress.excellentcrates.api.bootstrap.CratesCodecsRegistrar;
import su.nightexpress.excellentcrates.api.bootstrap.CratesPreBootstrapRegistrar;

@NullMarked
public class DefaultCratesPreBootstrapRegistrar implements CratesPreBootstrapRegistrar {

    private final ServiceRegistry         services;
    private final CratesCodecsRegistrar   codecs;
    private final CratesBackendsRegistrar backends;
    private final List<ModuleBootstrap>   modules;

    public DefaultCratesPreBootstrapRegistrar(ServiceRegistry services, CratesCodecsRegistrar codecs,
                                              CratesBackendsRegistrar backends) {
        this.services = services;
        this.codecs = codecs;
        this.backends = backends;
        this.modules = new ArrayList<>();
    }

    @Override
    public ServiceRegistry services() {
        return this.services;
    }

    @Override
    public CratesBackendsRegistrar backends() {
        return this.backends;
    }

    @Override
    public CratesCodecsRegistrar codecs() {
        return this.codecs;
    }

    @Override
    public void registerModule(ModuleBootstrap module) {
        this.modules.add(module);
    }

    public List<ModuleBootstrap> modules() {
        return Collections.unmodifiableList(this.modules);
    }
}
