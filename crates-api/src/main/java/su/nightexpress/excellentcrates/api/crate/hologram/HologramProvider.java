package su.nightexpress.excellentcrates.api.crate.hologram;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.excellentcrates.api.crate.hologram.editor.HologramEditor;

@NullMarked
public interface HologramProvider<T extends HologramSettings> {

    HologramType<T> getType();

    default Identifier getTypeId() {
        return getType().getId();
    }

    HologramHandler<T> getHandler();

    HologramEditor<T> getEditor();

    T createDefault();
}
