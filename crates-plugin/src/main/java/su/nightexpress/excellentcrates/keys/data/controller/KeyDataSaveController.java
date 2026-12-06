package su.nightexpress.excellentcrates.keys.data.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseTaskController;
import su.nightexpress.engine1.settings.ReadOnlySettings;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.keys.config.settings.KeyCoreSettings;
import su.nightexpress.excellentcrates.keys.data.KeyDataService;

@NullMarked
public class KeyDataSaveController extends BaseTaskController {

    private final KeyDataService                    dataService;
    private final ReadOnlySettings<KeyCoreSettings> settings;

    public KeyDataSaveController(CratesPlugin plugin, KeyDataService dataService,
                                 ReadOnlySettings<KeyCoreSettings> settings) {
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
