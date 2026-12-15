package su.nightexpress.excellentcrates.api.crate.dispatcher;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.dispatcher.MessageCall;
import su.nightexpress.engine.dispatcher.MessageDispatcher;
import su.nightexpress.engine.locale.type.LocalizedMessage;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholders;
import su.nightexpress.excellentcrates.api.reward.Reward;

@NullMarked
public final class CrateMessageCall extends MessageCall<CrateMessageCall> {

    private final CratePlaceholders placeholders;

    public CrateMessageCall(MessageDispatcher dispatcher, LocalizedMessage message, CratePlaceholders placeholders) {
        super(dispatcher, message);
        this.placeholders = placeholders;
    }

    public CrateMessageCall crate(Crate crate) {
        return this.with(this.placeholders.allPlaceholders(crate));
    }

    public CrateMessageCall crate(Crate crate, @Nullable Player viewer) {
        return this.with(this.placeholders.allPlaceholders(crate, viewer));
    }

    public CrateMessageCall reward(Crate crate, Reward reward) {
        return this.with(this.placeholders.allPlaceholders(crate, reward));
    }

    public CrateMessageCall reward(Crate crate, Reward reward, @Nullable Player viewer) {
        return this.with(this.placeholders.allPlaceholders(crate, reward, viewer));
    }
}