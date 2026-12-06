package su.nightexpress.excellentcrates.crates.data.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseTaskController;
import su.nightexpress.engine1.settings.ReadOnlySettings;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.crates.config.settings.CrateCoreSettings;
import su.nightexpress.excellentcrates.crates.data.CrateDataService;

@NullMarked
public class CrateDataSaveController extends BaseTaskController {

    private final CrateDataService                    dataService;
    private final ReadOnlySettings<CrateCoreSettings> settings;

    public CrateDataSaveController(CratesPlugin plugin,
                                   CrateDataService dataService,
                                   ReadOnlySettings<CrateCoreSettings> settings) {
        super(plugin);
        this.dataService = dataService;
        this.settings = settings;
    }

    @Override
    protected void onControllerReload() {
        this.stopTasks();
        this.runSaveTask();
    }

    @Override
    protected void onControllerShutdown() {
        this.save();
    }

    @Override
    protected void onControllerStart() {
        this.runSaveTask();
    }

    private void runSaveTask() {
        long period = this.settings.get().dataSaveInterval() * 20L;
        this.scheduler.runTaskTimerAsync(this::save, 0L, period);
    }

    private void save() {
        this.dataService.saveDirty();
    }
}
