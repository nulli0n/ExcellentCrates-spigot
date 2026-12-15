package su.nightexpress.excellentcrates.api.crate.dispatcher;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.action.ActionResult;
import su.nightexpress.engine.dispatcher.MessageDispatcher;
import su.nightexpress.engine.locale.LocaleKey;
import su.nightexpress.engine.locale.type.LocalizedMessage;
import su.nightexpress.engine.placeholder.PlaceholderApplier;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.registry.CrateReference;
import su.nightexpress.excellentcrates.api.reward.Reward;

@NullMarked
public interface CrateMessenger extends MessageDispatcher {

    @Override
    CrateMessageCall prepare(LocaleKey<LocalizedMessage> locale);

    @Override
    CrateMessageCall prepare(LocalizedMessage message);

    default boolean handleFeedback(Player player, Crate crate, ActionResult result) {
        return this.handleFeedback(player, crate, result, PlaceholderApplier.empty());
    }

    default boolean handleFeedback(Player player, Crate crate, ActionResult result, PlaceholderApplier placeholders) {
        return result.handleFeedback((locale, ctx) -> {
            this.prepare(locale).with(ctx).with(placeholders).crate(crate, player).send(player);
        });
    }

    default boolean handleFeedback(Player player, Crate crate, Reward reward, ActionResult result) {
        return result.handleFeedback((locale, ctx) -> {
            this.prepare(locale).with(ctx).reward(crate, reward, player).send(player);
        });
    }

    default boolean handleFeedback(Player player, CrateReference crateRef, ActionResult result) {
        return result.handleFeedback((locale, ctx) -> {
            Crate crate = crateRef.get();
            if (crate != null) {
                this.prepare(locale).with(ctx).crate(crate, player).send(player);
            }
            else {
                this.prepare(locale).with(ctx).send(player);
            }
        });
    }

    /* default boolean handleFeedback(Player player, CrateRewardReference itemRef, ActionResult result) {
        return result.handleFeedback((locale, ctx) -> {
            CrateWithReward target = itemRef.get();
            if (target != null) {
                this.prepare(locale).with(ctx).reward(target.crate(), target.reward(), player).send(player);
            }
            else {
                this.prepare(locale).with(ctx).send(player);
            }
        });
    } */

    default void send(LocaleKey<LocalizedMessage> locale, Crate crate, CommandSender target) {
        this.prepare(locale).crate(crate, target instanceof Player p ? p : null).send(target);
    }

    default void send(LocaleKey<LocalizedMessage> locale, Crate crate, Reward reward, CommandSender target) {
        this.prepare(locale).reward(crate, reward, target instanceof Player p ? p : null).send(target);
    }
}
