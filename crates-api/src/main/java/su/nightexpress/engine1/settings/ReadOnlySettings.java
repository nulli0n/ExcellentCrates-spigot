package su.nightexpress.engine1.settings;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface ReadOnlySettings<T> {

    T get();
}
