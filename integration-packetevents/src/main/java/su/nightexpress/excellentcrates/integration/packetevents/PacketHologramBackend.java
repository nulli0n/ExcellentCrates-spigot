package su.nightexpress.excellentcrates.integration.packetevents;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bootstrap.ModuleBridge;
import su.nightexpress.engine.component.NamedComponentBundle;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.service.ServiceRegistry;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.engine0.bootstrap.EngineServices;
import su.nightexpress.engine0.locale.LocaleConsumer;
import su.nightexpress.engine1.backend.BuiltBackend;
import su.nightexpress.engine1.backend.ModuleBackend;
import su.nightexpress.excellentcrates.api.CoreServices;
import su.nightexpress.excellentcrates.api.CratesPlugin;
import su.nightexpress.excellentcrates.api.bootstrap.CratesCodecsRegistrar;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramProvider;
import su.nightexpress.excellentcrates.integration.packetevents.controller.PlayerSessionController;
import su.nightexpress.excellentcrates.integration.packetevents.lang.PacketHologramLang;
import su.nightexpress.excellentcrates.integration.packetevents.settings.PacketHologramSettings;
import su.nightexpress.excellentcrates.integration.packetevents.settings.PacketHologramSettingsCodec;
import su.nightexpress.excellentcrates.integration.packetevents.ui.PacketHologramUIKeys;
import su.nightexpress.excellentcrates.integration.packetevents.ui.dialog.PacketHologramSettingsDialog;

@NullMarked
public final class PacketHologramBackend implements ModuleBackend<HologramProvider<?>> {

    private static final Identifier ID   = new Identifier("extension.packetevents_hologram");
    private static final String     NAME = "PacketEvents Hologram Feature";

    private final CratesCodecsRegistrar codecs;

    public PacketHologramBackend(CratesCodecsRegistrar codecs) {
        this.codecs = codecs;
    }

    @Override
    public BuiltBackend<HologramProvider<?>> bootstrap(ServiceRegistry services, ModuleBridge bridge) {
        NamedComponentBundle bundle = new NamedComponentBundle(ID, NAME);

        CratesPlugin plugin = services.require(CoreServices.PLUGIN);
        CoreUIService coreUI = services.require(CoreServices.UI);
        LocaleConsumer localeConsumer = services.require(EngineServices.LOCALE_CONSUMER);

        localeConsumer.consume(PacketHologramLang.UI);
        localeConsumer.consume(PacketHologramLang.ENUMS);

        coreUI.registerDialog(PacketHologramUIKeys.DIALOG_HOLOGRAM_SETTINGS, new PacketHologramSettingsDialog());

        HologramPacketManager packetHandler = new HologramPacketManager();
        PacketHologramHandler handler = new PacketHologramHandler(packetHandler);
        PacketHologramEditor editor = new PacketHologramEditor(coreUI);
        PacketHologramProvider provider = new PacketHologramProvider(handler, editor);
        PacketHologramSettingsCodec codec = new PacketHologramSettingsCodec(provider);

        this.codecs.registerHologram(provider.getTypeId(), PacketHologramSettings.class, codec);

        bundle.addComponent(new PlayerSessionController(plugin, handler));

        return new BuiltBackend<>(provider, bundle);
    }

}
