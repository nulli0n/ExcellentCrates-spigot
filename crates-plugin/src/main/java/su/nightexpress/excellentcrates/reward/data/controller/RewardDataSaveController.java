package su.nightexpress.excellentcrates.reward.data.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseTaskController;
import su.nightexpress.engine1.settings.ReadOnlySettings;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.reward.config.settings.RewardCoreSettings;
import su.nightexpress.excellentcrates.reward.data.RewardDataService;

@NullMarked
public class RewardDataSaveController extends BaseTaskController {

    private final RewardDataService                    dataService;
    private final ReadOnlySettings<RewardCoreSettings> settings;

    public RewardDataSaveController(CratesPlugin plugin,
                                    RewardDataService dataService,
                                    ReadOnlySettings<RewardCoreSettings> settings) {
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

    }

    @Override
    protected void onControllerStart() {
        this.runSaveTask();
    }

    private void runSaveTask() {
        long interval = this.settings.get().dataSaveInterval() * 20L;
        this.scheduler.runTaskTimerAsync(this::save, 0L, interval);
    }

    private void save() {
        this.dataService.saveDirty();
    }
}
