package su.nightexpress.excellentcrates.api.crate.hologram;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditor;
import su.nightexpress.nightcore.configuration.codec.ConfigCodec;

@NullMarked
public interface HologramProvider<T extends HologramSettings> {

    HologramType<T> getType();

    default Identifier getTypeId() {
        return getType().getId();
    }

    HologramRenderer<T> getRenderer();

    HologramEditor<T> getEditor();

    ConfigCodec<T> getCodec();

    T createDefault();
}
