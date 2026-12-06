package su.nightexpress.excellentcrates.reward.feature.limit.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseTaskController;
import su.nightexpress.engine1.settings.ReadOnlySettings;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.reward.feature.limit.db.RewardLimitCachedDataService;
import su.nightexpress.excellentcrates.reward.feature.limit.db.RewardLimitSettings;

@NullMarked
public class RewardLimitsSaveController extends BaseTaskController {

    private final RewardLimitCachedDataService          dataService;
    private final ReadOnlySettings<RewardLimitSettings> settings;

    public RewardLimitsSaveController(CratesPlugin plugin,
                                      RewardLimitCachedDataService dataService,
                                      ReadOnlySettings<RewardLimitSettings> settings) {
        super(plugin);
        this.dataService = dataService;
        this.settings = settings;
    }

    @Override
    protected void onControllerReload() {
        this.shutdown();
        this.start();
    }

    @Override
    protected void onControllerShutdown() {
        this.dataService.saveDirtyData();
    }

    @Override
    protected void onControllerStart() {
        this.runSaveTask();
    }

    private void runSaveTask() {
        long period = this.settings.get().dataSaveInterval() * 20L;
        this.scheduler.runTaskTimerAsync(this.dataService::saveDirtyData, 0L, period);
    }
}
