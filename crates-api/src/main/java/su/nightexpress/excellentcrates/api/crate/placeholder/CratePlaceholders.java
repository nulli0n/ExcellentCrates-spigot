package su.nightexpress.excellentcrates.api.crate.placeholder;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.placeholder.PlaceholderApplier;
import su.nightexpress.engine.service.PluginAPI;
import su.nightexpress.engine1.registry.TinyRegistry;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.reward.Reward;
import su.nightexpress.excellentcrates.api.reward.placeholder.RewardPlaceholder;

@NullMarked
public interface CratePlaceholders extends PluginAPI {

    void registerCratePlaceholder(CratePlaceholder placeholder);

    void registerRewardPlaceholder(RewardPlaceholder placeholder);

    TinyRegistry<CratePlaceholder> getCratePlaceholders();

    TinyRegistry<RewardPlaceholder> getRewardPlaceholders();

    PlaceholderApplier allPlaceholders(Crate crate);

    PlaceholderApplier allPlaceholders(Crate crate, @Nullable Player player);

    PlaceholderApplier allPlaceholders(Crate crate, Reward reward);

    PlaceholderApplier allPlaceholders(Crate crate, Reward reward, @Nullable Player player);

    @Deprecated
    default PlaceholderApplier playerPlaceholders(Crate crate, Player player) {
        return this.allPlaceholders(crate, player);
    }

    @Deprecated
    default PlaceholderApplier basePlaceholders(Crate crate) {
        return this.allPlaceholders(crate);
    }
}
