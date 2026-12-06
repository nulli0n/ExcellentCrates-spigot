package su.nightexpress.engine0.bootstrap;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.locale.LocaleView;
import su.nightexpress.engine.service.ServiceKey;
import su.nightexpress.engine0.locale.LocaleConsumer;
import su.nightexpress.engine0.locale.LocaleReloader;
import su.nightexpress.nightcore.userdata.UserDataManager;

@NullMarked
public final class EngineServices {

    public static final ServiceKey<LocaleView> LOCALE_VIEW = new ServiceKey<>(
        LocaleView.class, "locale_view"
    );

    public static final ServiceKey<LocaleReloader> LOCALE_RELOADER = new ServiceKey<>(
        LocaleReloader.class, "locale_reloader"
    );

    public static final ServiceKey<LocaleConsumer> LOCALE_CONSUMER = new ServiceKey<>(
        LocaleConsumer.class, "locale_consumer"
    );

    public static final ServiceKey<UserDataManager> USER_DATA = new ServiceKey<>(
        UserDataManager.class, "user_data"
    );

    private EngineServices() {
    }
}
