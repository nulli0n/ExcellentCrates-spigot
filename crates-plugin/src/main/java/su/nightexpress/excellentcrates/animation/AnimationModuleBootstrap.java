package su.nightexpress.excellentcrates.animation;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.component.BaseModuleBootstrap;
import su.nightexpress.engine.component.ComponentBundle;
import su.nightexpress.engine.service.ServiceRegistry;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.animation.api.StandardAnimationAPI;
import su.nightexpress.excellentcrates.animation.component.AnimationComponentBootstrapContext;
import su.nightexpress.excellentcrates.animation.component.editor.AnimationComponentEditorBootstrapContext;
import su.nightexpress.excellentcrates.animation.data.AnimationDataBootstrapContext;
import su.nightexpress.excellentcrates.animation.lang.AnimationsLang;
import su.nightexpress.excellentcrates.animation.pipeline.AnimationPipelineProcessor;
import su.nightexpress.excellentcrates.animation.pipeline.AnimationProfilePipelineStage;
import su.nightexpress.excellentcrates.animation.session.AnimationSessionController;
import su.nightexpress.excellentcrates.animation.session.AnimationSessionManager;
import su.nightexpress.excellentcrates.animation.session.AnimationSessionService;
import su.nightexpress.excellentcrates.animation.session.AnimationSessionTickController;
import su.nightexpress.excellentcrates.animation.session.api.StandardAnimationSessionAPI;
import su.nightexpress.excellentcrates.animation.style.AnimationTypeBootstrapContext;
import su.nightexpress.excellentcrates.api.CoreServices;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.api.animation.AnimationAPI;
import su.nightexpress.excellentcrates.api.animation.AnimationRegistry;
import su.nightexpress.excellentcrates.api.animation.session.AnimationSessionAPI;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessageDispatcher;
import su.nightexpress.excellentcrates.api.crate.pipeline.PipelinePhase;
import su.nightexpress.excellentcrates.api.crate.pipeline.PipelineStageOrder;
import su.nightexpress.excellentcrates.api.crate.registry.CrateRegistry;

@NullMarked
public class AnimationModuleBootstrap extends BaseModuleBootstrap {

    @Override
    public void onRegister(ServiceRegistry services) {
        CratesPlugin plugin = services.require(CoreServices.PLUGIN);
        CoreUIService coreUI = services.require(CoreServices.UI);
        CrateMessageDispatcher dispatcher = services.require(CoreServices.MESSAGE_DISPATCHER);

        CrateRegistry crates = services.require(CoreServices.CRATE_REGISTRY);
        AnimationRegistry animations = new DefaultAnimationRegistry();

        plugin.injectLang(AnimationsLang.class);

        // -------------------------------
        // Data & IO Bootstrap Context
        // -------------------------------

        AnimationDataBootstrapContext dataContext = new AnimationDataBootstrapContext(plugin, animations);
        this.registerComponent(dataContext);

        // -------------------------------
        // Animation Variant Bootstrap Context
        // -------------------------------

        AnimationTypeBootstrapContext variantContext = new AnimationTypeBootstrapContext(plugin, animations);
        this.registerComponent(variantContext);

        // -------------------------------
        // Animation Component Bootstrap Context
        // -------------------------------

        AnimationComponentBootstrapContext componentContext = new AnimationComponentBootstrapContext();
        AnimationComponentEditorBootstrapContext editorContext = new AnimationComponentEditorBootstrapContext(
            plugin, coreUI, dispatcher, crates, animations
        );

        this.registerComponent(editorContext);

        // -------------------------------
        // Animation Session Management
        // -------------------------------

        AnimationSessionManager sessionManager = new AnimationSessionManager();
        AnimationSessionService sessionService = new AnimationSessionService(sessionManager);
        AnimationSessionController sessionController = new AnimationSessionController(plugin, sessionManager);
        AnimationSessionTickController tickController = new AnimationSessionTickController(plugin, sessionManager);
        AnimationSessionAPI sessionAPI = new StandardAnimationSessionAPI(sessionService);
        this.registerComponent(sessionController);
        this.registerComponent(tickController);

        // -------------------------------
        // Animation Play Service Registration
        // -------------------------------

        this.bridge.requireAvailable(CoreServices.CRATES, cratesApi -> {
            cratesApi.data().registerExtension(componentContext.getDataExtension());
            cratesApi.editor().registerExtension(editorContext.getEditorExtension());

            this.bridge.onAvailable(CoreServices.REWARDS, rewardsApi -> {
                AnimationPlayService playService = new AnimationPlayService(
                    animations, sessionService, rewardsApi.getView()
                );

                cratesApi.pipeline().registerStage(
                    PipelinePhase.PRE_ROLL,
                    PipelineStageOrder.PRE_ROLL_ANIMATION,
                    new AnimationProfilePipelineStage(animations, sessionService, dispatcher)
                );
                cratesApi.pipeline().registerProcessor(
                    new AnimationPipelineProcessor(animations, playService, dispatcher)
                );
            });
        });

        AnimationAPI api = new StandardAnimationAPI(animations, sessionAPI);
        services.register(CoreServices.ANIMATION, api);
    }

    @Override
    protected ComponentBundle buildComponent(ServiceRegistry services) {
        return new AnimationModule();
    }
}
