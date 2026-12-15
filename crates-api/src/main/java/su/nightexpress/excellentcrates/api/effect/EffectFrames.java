package su.nightexpress.excellentcrates.api.effect;

import org.jspecify.annotations.NullMarked;

@NullMarked
public record EffectFrames(int maxFrames, int tickInterval, int pauseTicks) {
}
