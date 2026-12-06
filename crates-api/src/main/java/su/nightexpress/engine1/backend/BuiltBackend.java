package su.nightexpress.engine1.backend;

import java.util.Optional;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.component.PluginComponent;

@NullMarked
public record BuiltBackend<H>(H handler, @Nullable PluginComponent component) {

    public Optional<PluginComponent> getComponent() {
        return Optional.ofNullable(this.component);
    }

    public static <H> BuiltBackend<H> of(H handler) {
        return new BuiltBackend<>(handler, null);
    }
}