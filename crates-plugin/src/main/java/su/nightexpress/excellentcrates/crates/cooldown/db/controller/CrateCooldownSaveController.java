package su.nightexpress.excellentcrates.crates.cooldown.db.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseTaskController;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.crates.cooldown.db.CrateCooldownCachedDataService;

@NullMarked
public class CrateCooldownSaveController extends BaseTaskController {

    private final CrateCooldownCachedDataService dataService;
    private final int                            dataSaveInterval;

    public CrateCooldownSaveController(CratesPlugin plugin,
                                       CrateCooldownCachedDataService dataService,
                                       int dataSaveInterval) {
        super(plugin);
        this.dataService = dataService;
        this.dataSaveInterval = dataSaveInterval;
    }

    @Override
    protected void onControllerReload() {
        this.stopTasks();
        this.runSaveTask();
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
        this.scheduler.runTaskTimerAsync(this.dataService::saveDirtyData, 0L, this.dataSaveInterval * 20L);
    }
}
