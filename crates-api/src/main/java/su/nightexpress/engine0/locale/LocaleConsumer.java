package su.nightexpress.engine0.locale;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.locale.LocaleNamespace;
import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface LocaleConsumer extends PluginAPI {

    void consume(LocaleNamespace namespace);
}