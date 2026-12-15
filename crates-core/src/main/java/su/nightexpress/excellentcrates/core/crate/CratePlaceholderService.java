package su.nightexpress.excellentcrates.core.crate;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.placeholder.PlaceholderApplier;
import su.nightexpress.engine1.registry.SimpleRegistry;
import su.nightexpress.engine1.registry.TinyRegistry;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholder;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholders;
import su.nightexpress.excellentcrates.api.reward.Reward;
import su.nightexpress.excellentcrates.api.reward.crate.CrateRewardEntry;
import su.nightexpress.excellentcrates.api.reward.crate.CrateRewardsComponent;
import su.nightexpress.excellentcrates.api.reward.placeholder.RewardPlaceholder;
import su.nightexpress.excellentcrates.core.SharedPlaceholders;
import su.nightexpress.nightcore.util.NumberUtil;

@NullMarked
public class CratePlaceholderService implements CratePlaceholders {

    private final TinyRegistry<CratePlaceholder>  cratePlaceholders;
    private final TinyRegistry<RewardPlaceholder> rewardPlaceholders;

    public CratePlaceholderService() {
        this.cratePlaceholders = new SimpleRegistry<>();
        this.rewardPlaceholders = new SimpleRegistry<>();
    }

    @Override
    public void registerCratePlaceholder(CratePlaceholder placeholder) {
        this.cratePlaceholders.register(placeholder);
    }

    @Override
    public void registerRewardPlaceholder(RewardPlaceholder placeholder) {
        this.rewardPlaceholders.register(placeholder);
    }

    @Override
    public TinyRegistry<CratePlaceholder> getCratePlaceholders() {
        return this.cratePlaceholders;
    }

    @Override
    public TinyRegistry<RewardPlaceholder> getRewardPlaceholders() {
        return this.rewardPlaceholders;
    }

    @Override
    public PlaceholderApplier allPlaceholders(Crate crate) {
        return this.allPlaceholders(crate, (Player) null);
    }

    @Override
    public PlaceholderApplier allPlaceholders(Crate crate, @Nullable Player player) {
        return builder -> {
            if (player != null) {
                this.cratePlaceholders.forEach(placeholder -> {
                    builder.apply(placeholder.apply(crate, player));
                });
            }

            builder.with(SharedPlaceholders.CRATE_ID, () -> crate.id().value());
            builder.with(SharedPlaceholders.CRATE_NAME, () -> crate.getDisplay().getName());
            builder.with(SharedPlaceholders.CRATE_DESCRIPTION, () -> String.join("\n", crate.getDisplay().getLore()));

            this.cratePlaceholders.forEach(placeholder -> {
                builder.apply(placeholder.apply(crate));
            });
        };
    }

    public PlaceholderApplier allPlaceholders(Crate crate, Reward reward) {
        return this.allPlaceholders(crate, reward, null);
    }

    public PlaceholderApplier allPlaceholders(Crate crate, Reward reward, @Nullable Player player) {
        return ctx -> ctx
            .apply(this.allPlaceholders(crate, player))
            .apply(this.inCratePlaceholders(crate, reward, player))
            .apply(this.baseRewardPlaceholders(reward, player));
    }

    private PlaceholderApplier inCratePlaceholders(Crate crate, Reward reward, @Nullable Player player) {
        return ctx -> {
            CrateRewardsComponent component = crate.getComponentOrNull(CrateComponentKeys.REWARDS);
            if (component == null) return;

            CrateRewardEntry rewardEntry = component.getReward(reward.rawId());
            if (rewardEntry == null) return; // Reward is not in the crate, nothing to replace.

            this.rewardPlaceholders.forEach(placeholder -> {
                ctx.apply(placeholder.applyInCrate(crate, reward, player));
            });
        };
    }

    private PlaceholderApplier baseRewardPlaceholders(Reward reward, @Nullable Player player) {
        return ctx -> {
            ctx.with(SharedPlaceholders.REWARD_ID, () -> reward.rawId().value());
            ctx.with(SharedPlaceholders.REWARD_WEIGHT, () -> NumberUtil.format(reward.getWeight()));

            this.rewardPlaceholders.forEach(placeholder -> ctx.apply(placeholder.applyBase(reward, player)));
        };
    }
}
