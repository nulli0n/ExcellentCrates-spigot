package su.nightexpress.excellentcrates.integration.packetevents;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.CratesFeature;
import su.nightexpress.excellentcrates.api.bootstrap.CratesPreBootstrapRegistrar;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramBackendIds;

@NullMarked
public final class PacketHologramFeature implements CratesFeature {

    @Override
    public void install(CratesPreBootstrapRegistrar registrar) {
        PacketHologramBackend backend = new PacketHologramBackend();

        registrar.backends().registerHologram(HologramBackendIds.PACKET_EVENTS, backend);
    }
}
