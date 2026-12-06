package su.nightexpress.excellentcrates.api.crate.hologram.editor;

import java.util.function.Consumer;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;

@NullMarked
public interface HologramEditor<T extends HologramSettings> {

    ActionResult openEditor(Player player, HologramEditorContext<T> context, Consumer<HologramSettings> onSubmit);
}
