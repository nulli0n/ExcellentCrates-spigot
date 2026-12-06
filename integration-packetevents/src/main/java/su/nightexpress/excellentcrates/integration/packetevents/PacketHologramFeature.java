package su.nightexpress.excellentcrates.integration.packetevents;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.CratesFeature;
import su.nightexpress.excellentcrates.api.bootstrap.CratesBackendsRegistrar;
import su.nightexpress.excellentcrates.api.bootstrap.CratesCodecsRegistrar;
import su.nightexpress.excellentcrates.api.bootstrap.CratesPreBootstrapRegistrar;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramBackendIds;

@NullMarked
public final class PacketHologramFeature implements CratesFeature {

    @Override
    public void install(CratesPreBootstrapRegistrar registrar) {
        CratesCodecsRegistrar codecs = registrar.codecs();
        CratesBackendsRegistrar backends = registrar.backends();

        PacketHologramBackend backend = new PacketHologramBackend(codecs);
        backends.registerHologram(HologramBackendIds.PACKET_EVENTS, backend);
    }
}
