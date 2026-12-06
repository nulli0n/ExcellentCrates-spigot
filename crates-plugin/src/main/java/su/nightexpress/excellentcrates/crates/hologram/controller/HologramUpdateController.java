package su.nightexpress.excellentcrates.crates.hologram.controller;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseTaskController;
import su.nightexpress.engine1.settings.ReadOnlySettings;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.crates.hologram.HologramDisplayService;
import su.nightexpress.excellentcrates.crates.hologram.settings.HologramModuleSettings;

@NullMarked
public class HologramUpdateController extends BaseTaskController {

    private final HologramDisplayService                   displayService;
    private final ReadOnlySettings<HologramModuleSettings> settings;

    public HologramUpdateController(CratesPlugin plugin,
                                    HologramDisplayService displayService,
                                    ReadOnlySettings<HologramModuleSettings> settings) {
        super(plugin);
        this.displayService = displayService;
        this.settings = settings;
    }

    @Override
    protected void onControllerReload() {
        this.displayService.removeAll();
        this.stopTasks();
        this.startHologramUpdateTask();
    }

    @Override
    protected void onControllerShutdown() {
        this.displayService.removeAll();
    }

    @Override
    protected void onControllerStart() {
        this.startHologramUpdateTask();
    }

    private void startHologramUpdateTask() {
        long interval = this.settings.get().updateInterval() * 20L;
        this.scheduler.runTaskTimer(this::updateHolograms, 0L, interval);
    }

    private void updateHolograms() {
        this.displayService.updateHolograms();
    }
}
