package su.nightexpress.excellentcrates.api;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.DatabaseClient;
import su.nightexpress.engine.service.ServiceKey;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.api.animation.AnimationAPI;
import su.nightexpress.excellentcrates.api.cost.CostAPI;
import su.nightexpress.excellentcrates.api.crate.CratesAPI;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessageDispatcher;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessenger;
import su.nightexpress.excellentcrates.api.crate.placeholder.CratePlaceholders;
import su.nightexpress.excellentcrates.api.crate.registry.CrateRegistry;
import su.nightexpress.excellentcrates.api.key.KeysAPI;
import su.nightexpress.excellentcrates.api.preview.PreviewAPI;
import su.nightexpress.excellentcrates.api.rarity.RarityAPI;
import su.nightexpress.excellentcrates.api.reward.RewardsAPI;

@NullMarked
public final class CoreServices {

    public static final ServiceKey<CratesPlugin> PLUGIN = new ServiceKey<>(
        CratesPlugin.class, "plugin"
    );

    public static final ServiceKey<CoreUIService> UI = new ServiceKey<>(
        CoreUIService.class, "ui"
    );

    public static final ServiceKey<DatabaseClient> DATABASE = new ServiceKey<>(
        DatabaseClient.class, "database"
    );

    public static final ServiceKey<CrateRegistry> CRATE_REGISTRY = new ServiceKey<>(
        CrateRegistry.class, "crate_registry"
    );

    public static final ServiceKey<CratePlaceholders> CRATE_PLACEHOLDERS = new ServiceKey<>(
        CratePlaceholders.class, "crate_placeholders"
    );

    public static final ServiceKey<CrateMessageDispatcher> MESSAGE_DISPATCHER = new ServiceKey<>(
        CrateMessageDispatcher.class, "crate_message_dispatcher"
    );

    public static final ServiceKey<CrateMessenger> CRATE_MESSENGER = new ServiceKey<>(
        CrateMessenger.class, "crate_messenger"
    );

    public static final ServiceKey<CratesAPI>    CRATES    = new ServiceKey<>(CratesAPI.class, "crates");
    public static final ServiceKey<KeysAPI>      KEYS      = new ServiceKey<>(KeysAPI.class, "keys");
    public static final ServiceKey<RarityAPI>    RARITY    = new ServiceKey<>(RarityAPI.class, "rarity");
    public static final ServiceKey<RewardsAPI>   REWARDS   = new ServiceKey<>(RewardsAPI.class, "rewards");
    public static final ServiceKey<CostAPI>      COST      = new ServiceKey<>(CostAPI.class, "cost");
    public static final ServiceKey<PreviewAPI>   PREVIEW   = new ServiceKey<>(PreviewAPI.class, "preview");
    public static final ServiceKey<AnimationAPI> ANIMATION = new ServiceKey<>(AnimationAPI.class, "animation");

    private CoreServices() {
    }
}
