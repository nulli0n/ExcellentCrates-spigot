package su.nightexpress.excellentcrates.effect;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bootstrap.EngineServices;
import su.nightexpress.engine.bukkit.particle.ParticleSystem;
import su.nightexpress.engine.component.BaseModuleBootstrap;
import su.nightexpress.engine.component.ComponentBundle;
import su.nightexpress.engine.locale.LocaleConsumer;
import su.nightexpress.engine.service.ServiceRegistry;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.excellentcrates.api.CoreServices;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.api.bootstrap.CratesCodecsRegistrar;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessageDispatcher;
import su.nightexpress.excellentcrates.effect.component.EffectComponentBootstrapContext;
import su.nightexpress.excellentcrates.effect.data.EffectDataBootstrapContext;
import su.nightexpress.excellentcrates.effect.instance.EffectInstanceBootstrapContext;
import su.nightexpress.excellentcrates.effect.lang.EffectLocale;
import su.nightexpress.excellentcrates.effect.lang.EffectsLang;
import su.nightexpress.excellentcrates.effect.model.DefaultEffectModels;
import su.nightexpress.excellentcrates.effect.model.EffectModelBootstrapContext;

@NullMarked
public class EffectsModuleBootstrap extends BaseModuleBootstrap {

    private final CratesCodecsRegistrar codecs;
    private final ParticleSystem        particles;

    public EffectsModuleBootstrap(CratesCodecsRegistrar codecs, ParticleSystem particles) {
        super();
        this.codecs = codecs;
        this.particles = particles;
    }

    @Override
    public void onRegister(ServiceRegistry services) {
        CratesPlugin plugin = services.require(CoreServices.PLUGIN);
        CoreUIService coreUI = services.require(CoreServices.UI);
        CrateMessageDispatcher dispatcher = services.require(CoreServices.MESSAGE_DISPATCHER);
        LocaleConsumer localeConsumer = services.require(EngineServices.LOCALE_CONSUMER);

        localeConsumer.consume(EffectLocale.ROOT);
        plugin.injectLang(EffectsLang.class);

        EffectDataBootstrapContext dataContext = new EffectDataBootstrapContext(services, this.codecs, this.particles);

        EffectComponentBootstrapContext componentContext = new EffectComponentBootstrapContext(
            plugin, coreUI, dispatcher, dataContext.effectRegistry, this.codecs.effect()
        );

        EffectModelBootstrapContext modelContext = new EffectModelBootstrapContext(coreUI, this.particles.parser());

        EffectInstanceBootstrapContext instanceContext = new EffectInstanceBootstrapContext(
            plugin, this.particles.spawner()
        );

        DefaultEffectModels.registerDefaults(dataContext.effectRegistrar, coreUI);

        this.registerComponent(dataContext);
        this.registerComponent(componentContext);
        this.registerComponent(modelContext);
        this.registerComponent(instanceContext);

        this.bridge.requireAvailable(CoreServices.CRATES, cratesApi -> {
            cratesApi.data().registerExtension(componentContext.getDataExtension());
            cratesApi.editor().registerExtension(componentContext.getEditorExtension());
            cratesApi.blocks().ifPresent(blocksApi -> {
                blocksApi.addObserver(instanceContext.getPositionObserver());
            });
        });
    }

    @Override
    protected ComponentBundle buildComponent(ServiceRegistry services) {
        return new EffectsModule();
    }
}
