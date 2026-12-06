package su.nightexpress.excellentcrates.animation.session;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseTaskController;
import su.nightexpress.excellentcrates.api.animation.AnimationInstance;
import su.nightexpress.nightcore.NightCorePlugin;

@NullMarked
public class AnimationSessionTickController extends BaseTaskController {

    private final AnimationSessionManager sessionManager;

    public AnimationSessionTickController(NightCorePlugin plugin, AnimationSessionManager sessionManager) {
        super(plugin);
        this.sessionManager = sessionManager;
    }

    @Override
    protected void onControllerReload() {

    }

    @Override
    protected void onControllerShutdown() {
        this.stopAllSessions();
    }

    @Override
    protected void onControllerStart() {
        this.runInstanceTickTask();
    }

    private void runInstanceTickTask() {
        this.scheduler.runTaskTimer(this::tickSessions, 0, 1L);
    }

    private void tickSessions() {
        this.sessionManager.purgeStoppedSessions();

        for (AnimationInstance session : this.sessionManager.getSessions()) {
            if (!session.tick()) {
                session.stop();
            }
        }
    }

    private void stopAllSessions() {
        for (AnimationInstance session : this.sessionManager.getSessions()) {
            session.stop();
        }

        this.sessionManager.purgeStoppedSessions();
    }
}
