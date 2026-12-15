package su.nightexpress.excellentcrates.core.dispatcher;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.dispatcher.MessageDispatchRequest;
import su.nightexpress.engine.dispatcher.MessageDispatcher;
import su.nightexpress.engine.locale.LocaleKey;
import su.nightexpress.engine.locale.type.LocalizedMessage;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessageCall;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessenger;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholders;

@NullMarked
public class DefaultCrateMessenger implements CrateMessenger {

    private final MessageDispatcher delegate;
    private final CratePlaceholders placeholders;

    public DefaultCrateMessenger(MessageDispatcher delegate, CratePlaceholders placeholders) {
        this.delegate = delegate;
        this.placeholders = placeholders;
    }

    @Override
    public CrateMessageCall prepare(LocaleKey<LocalizedMessage> locale) {
        return this.prepare(locale.get());
    }

    @Override
    public CrateMessageCall prepare(LocalizedMessage message) {
        return new CrateMessageCall(this.delegate, message, this.placeholders);
    }

    @Override
    public void dispatch(MessageDispatchRequest request) {
        this.delegate.dispatch(request);
    }
}
