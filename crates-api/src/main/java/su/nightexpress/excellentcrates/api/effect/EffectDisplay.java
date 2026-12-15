package su.nightexpress.excellentcrates.api.effect;

import java.util.List;

import org.jspecify.annotations.NullMarked;

@NullMarked
public record EffectDisplay(String name, List<String> description) {

}
