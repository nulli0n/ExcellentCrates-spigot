package su.nightexpress.excellentcrates.api.crate.registry;

import java.util.Optional;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.Crate;

@NullMarked
public class CrateReference {

    private final Identifier    id;
    private final CrateRegistry registry;

    public CrateReference(Identifier id, CrateRegistry registry) {
        this.id = id;
        this.registry = registry;
    }

    protected CrateReference(CrateReference other) {
        this.id = other.id();
        this.registry = other.registry;
    }

    public Identifier id() {
        return this.id;
    }

    public @Nullable Crate get() {
        return this.registry.get(this.id);
    }

    public Optional<Crate> optional() {
        return Optional.ofNullable(this.get());
    }

    public Crate require() {
        Crate crate = this.get();
        if (crate == null) throw new IllegalStateException("Crate '" + this.id() + "' no longer exists.");
        return crate;
    }
}