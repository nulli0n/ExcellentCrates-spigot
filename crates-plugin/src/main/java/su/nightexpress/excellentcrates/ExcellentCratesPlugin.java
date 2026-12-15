package su.nightexpress.excellentcrates;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.bukkit.plugin.PluginManager;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

import su.nightexpress.engine.bootstrap.EngineServices;
import su.nightexpress.engine.component.ComponentBundle;
import su.nightexpress.engine.component.ModuleBootstrap;
import su.nightexpress.engine.placeholder.PlaceholderAPIResolver;
import su.nightexpress.engine.plugin.DefaultPluginPaths;
import su.nightexpress.engine.plugin.PluginPaths;
import su.nightexpress.engine.service.ServiceRegistry;
import su.nightexpress.engine1.dispatcher.MessageDispatcher;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.engine1.ui.menu.MenuRegistry;
import su.nightexpress.excellentcrates.api.CoreServices;
import su.nightexpress.excellentcrates.api.CratesFeature;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.api.PluginAPIConfiguration;
import su.nightexpress.excellentcrates.api.common.cooldown.CooldownOptions;
import su.nightexpress.excellentcrates.api.common.cooldown.CooldownOptionsCodec;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessageDispatcher;
import su.nightexpress.excellentcrates.api.engine.event.ExcellentCratesModulesRegisteredEvent;
import su.nightexpress.excellentcrates.api.engine.event.ExcellentCratesModulesResolvedEvent;
import su.nightexpress.excellentcrates.api.engine.event.ExcellentCratesPreBootstrapEvent;
import su.nightexpress.excellentcrates.core.SharedDirectories;
import su.nightexpress.excellentcrates.core.crate.CratePlaceholderService;
import su.nightexpress.excellentcrates.core.dispatcher.DefaultCrateMessenger;
import su.nightexpress.excellentcrates.core.dispatcher.StandardMessageDispatcher;
import su.nightexpress.excellentcrates.core.lang.Lang;
import su.nightexpress.excellentcrates.core.permission.Perms;
import su.nightexpress.excellentcrates.core.ui.DefaultCoreUIService;
import su.nightexpress.excellentcrates.core.ui.DefaultMenuRegistry;
import su.nightexpress.excellentcrates.crates.registry.DefaultCrateRegistry;
import su.nightexpress.excellentcrates.effect.EffectsFeature;
import su.nightexpress.excellentcrates.engine.command.PluginCommandRegistrar;
import su.nightexpress.excellentcrates.engine.config.PluginConfigBootstrapContext;
import su.nightexpress.excellentcrates.engine.database.DatabaseBootstrapContext;
import su.nightexpress.excellentcrates.engine.dispatcher.DefaultCrateMessageDispatcher;
import su.nightexpress.excellentcrates.engine.locale.PluginLocaleBootstrapContext;
import su.nightexpress.excellentcrates.engine.module.ModuleBootstrapContext;
import su.nightexpress.excellentcrates.integration.packetevents.PacketHologramFeature;
import su.nightexpress.excellentcrates.integration.papi.PlaceholderAPIConfiguration;
import su.nightexpress.excellentcrates.plugin.bootstrap.CrateBackends;
import su.nightexpress.excellentcrates.plugin.bootstrap.CrateCodecs;
import su.nightexpress.excellentcrates.plugin.bootstrap.DefaultCratesPreBootstrapRegistrar;
import su.nightexpress.nightcore.NightPlugin;
import su.nightexpress.nightcore.bridge.key.KeyDomain;
import su.nightexpress.nightcore.config.PluginDetails;
import su.nightexpress.nightcore.configuration.codec.ConfigCodecs;
import su.nightexpress.nightcore.integration.placeholder.PAPI;
import su.nightexpress.nightcore.util.Plugins;

@NullMarked
public class ExcellentCratesPlugin extends NightPlugin implements CratesPlugin {

    private final ComponentBundle              core          = new ComponentBundle();
    private final List<PlaceholderAPIResolver> papiResolvers = new ArrayList<>();

    @Nullable
    private KeyDomain keyDomain;

    @Override
    protected PluginDetails getDefaultDetails() {
        return PluginDetails.create("Crates", new String[]{"see-config-folder"});
    }

    @Override
    protected boolean disableCommandManager() {
        return true;
    }

    @Override
    protected void addRegistries() {
        this.registerLang(Lang.class);
    }

    @Override
    protected void registerCommands() {

    }

    @Override
    public void enable() {
        this.keyDomain = KeyDomain.of(this);

        ServiceRegistry services = new ServiceRegistry();
        CrateBackends backends = new CrateBackends();
        CrateCodecs codecs = new CrateCodecs();
        PluginPaths paths = DefaultPluginPaths.standard(this.dataPath());

        ConfigCodecs.register(CooldownOptions.class, CooldownOptionsCodec.INSTANCE);

        MenuRegistry menuRegistry = new DefaultMenuRegistry();

        // Create bootstrap contexts for configuration, database, and modules
        PluginConfigBootstrapContext configContext = new PluginConfigBootstrapContext(this);
        PluginLocaleBootstrapContext localeContext = new PluginLocaleBootstrapContext(
            this, configContext.settings.get()::prefix
        );
        DatabaseBootstrapContext dbContext = new DatabaseBootstrapContext(this);

        // Create core services and dependencies
        MessageDispatcher dispatcher = new StandardMessageDispatcher(() -> configContext.settings.get().prefix());
        CoreUIService uiService = new DefaultCoreUIService(menuRegistry, this.dialogRegistry);

        CratePlaceholderService cratePlaceholders = new CratePlaceholderService();
        CrateMessageDispatcher crateDispatcher = new DefaultCrateMessageDispatcher(dispatcher, cratePlaceholders);

        services.register(CoreServices.PLUGIN, this);
        services.register(CoreServices.UI, uiService);
        services.register(CoreServices.DATABASE, dbContext.databaseClient);
        services.register(CoreServices.CRATE_REGISTRY, new DefaultCrateRegistry());
        services.register(CoreServices.CRATE_PLACEHOLDERS, cratePlaceholders);
        services.register(CoreServices.MESSAGE_DISPATCHER, crateDispatcher);
        services.register(CoreServices.CRATE_MESSENGER, new DefaultCrateMessenger(
            localeContext.dispatcher, cratePlaceholders)
        );
        services.register(EngineServices.PATHS, paths);
        services.register(EngineServices.LOCALE_VIEW, localeContext.registry);
        services.register(EngineServices.LOCALE_CONSUMER, localeContext.session);
        services.register(EngineServices.LOCALE_RELOADER, localeContext.reloader);
        services.register(EngineServices.USER_SERVICE, this.getUserDataManager());

        this.core.addComponent(configContext.getComponent());
        this.core.addComponent(localeContext.getComponent());
        this.core.addComponent(new PluginCommandRegistrar(this, this.core, configContext.settings, dispatcher));

        if (PAPI.isPresent()) {
            this.core.addComponent(PlaceholderAPIConfiguration.configure(this, this.papiResolvers));
        }

        List<CratesFeature> features = new ArrayList<>();

        if (Plugins.isInstalled("packetevents")) {
            features.add(new PacketHologramFeature());
        }

        features.add(new EffectsFeature());

        this.startCore(services, codecs, backends, features, () -> {
            localeContext.session.finish();
        });

        this.registerPermissions(Perms.ROOT);

        PluginAPIConfiguration.configure(this, services);
    }

    private void startCore(ServiceRegistry services,
                           CrateCodecs codecs,
                           CrateBackends backends,
                           List<CratesFeature> features,
                           Runnable preRun) {
        PluginManager pluginManager = this.getPluginManager();
        DefaultCratesPreBootstrapRegistrar registrar = new DefaultCratesPreBootstrapRegistrar(
            services, codecs, backends
        );

        // Fill built-in modules first.
        ModuleBootstrapContext moduleContext = new ModuleBootstrapContext(this, codecs, backends);
        moduleContext.getBootstraps().forEach(registrar::registerModule);

        // Install all features provided by the plugin.
        features.forEach(feature -> feature.install(registrar));

        pluginManager.callEvent(new ExcellentCratesPreBootstrapEvent(registrar));

        backends.freeze();

        List<ModuleBootstrap> modules = registrar.modules();

        for (ModuleBootstrap module : modules) {
            module.onRegister(services);
        }

        pluginManager.callEvent(new ExcellentCratesModulesRegisteredEvent(services));
        //this.getPluginManager().callEvent(new CratesBootstrapRegisterEvent(services));

        for (ModuleBootstrap module : modules) {
            this.core.addComponent(module.onResolve(services));
        }

        pluginManager.callEvent(new ExcellentCratesModulesResolvedEvent(services));
        //this.getPluginManager().callEvent(new CratesBootstrapResolveEvent(services));

        preRun.run();
        codecs.freeze();
        this.core.start();

        //this.getPluginManager().callEvent(new CratesLaunchEvent());
    }

    @Override
    public void addPlaceholderAPIResolver(PlaceholderAPIResolver resolver) {
        this.papiResolvers.add(resolver);
    }

    @Override
    public void disable() {
        this.core.shutdown();
    }

    @Override
    public void reload() {
        this.langRegistry.loadLocale();
        this.core.reload();
    }

    @Override
    public KeyDomain keyDomain() {
        return Objects.requireNonNull(this.keyDomain);
    }

    @Override
    public Path configPath() {
        return this.dataPath().resolve(SharedDirectories.DIR_CONFIG);
    }

    @Override
    public Path objectsPath() {
        return this.dataPath().resolve(SharedDirectories.DIR_OBJECTS);
    }

    @Override
    public Path menuPath() {
        return this.dataPath().resolve(SharedDirectories.DIR_MENU);
    }

    @Override
    public Path logsPath() {
        return this.dataPath().resolve(SharedDirectories.DIR_LOGS);
    }
}
