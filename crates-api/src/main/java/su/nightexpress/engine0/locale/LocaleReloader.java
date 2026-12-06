package su.nightexpress.engine0.locale;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.service.PluginAPI;

@NullMarked
public interface LocaleReloader extends PluginAPI {

    void reload();
}
