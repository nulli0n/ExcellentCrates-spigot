package su.nightexpress.engine1.backend;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine.bootstrap.ModuleBridge;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.service.ServiceRegistry;

@NullMarked
public final class BackendRegistry<H> {

    private static final Logger LOGGER = LoggerFactory.getLogger(BackendRegistry.class);

    private final Map<Identifier, ModuleBackend<H>> backends   = new HashMap<>();
    private final List<UnaryOperator<H>>            decorators = new ArrayList<>();

    private @Nullable Identifier fallbackId;
    private boolean              frozen;

    public void register(Identifier id, ModuleBackend<H> backend) {
        this.ensureMutable();
        this.backends.put(id, backend);
    }

    public void registerDefault(Identifier id, ModuleBackend<H> backend) {
        this.register(id, backend);
        this.fallbackId = id;
    }

    public void registerDecorator(UnaryOperator<H> decorator) {
        this.ensureMutable();
        this.decorators.add(decorator);
    }

    public void freeze() {
        this.frozen = true;
    }

    public BuiltBackend<H> buildAndDecorate(Identifier desiredId, ServiceRegistry services, ModuleBridge bridge) {
        ModuleBackend<H> backend = this.backends.get(desiredId);
        if (backend == null) {
            if (this.fallbackId == null) {
                throw new IllegalStateException(
                    "Backend '" + desiredId + "' is not registered and no default backend is registered"
                );
            }
            LOGGER.warn("Backend '{}' is not registered, falling back to '{}'", desiredId, fallbackId);
            backend = this.backends.get(fallbackId);
        }
        if (backend == null) {
            throw new IllegalStateException(
                "Neither desired backend '" + desiredId + "' nor fallback '" + fallbackId + "' is registered"
            );
        }

        BuiltBackend<H> built = backend.bootstrap(services, bridge);

        H handler = built.handler();
        for (UnaryOperator<H> decorator : this.decorators) {
            handler = decorator.apply(handler);
        }

        return new BuiltBackend<>(handler, built.component());
    }

    private void ensureMutable() {
        if (this.frozen) {
            throw new IllegalStateException("BackendRegistry is already frozen");
        }
    }
}