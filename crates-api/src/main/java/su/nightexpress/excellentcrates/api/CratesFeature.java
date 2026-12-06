package su.nightexpress.excellentcrates.api;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.excellentcrates.api.bootstrap.CratesPreBootstrapRegistrar;

@NullMarked
@FunctionalInterface
public interface CratesFeature {

    void install(CratesPreBootstrapRegistrar registrar);
}
