package su.nightexpress.excellentcrates.api.effect.editor;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.excellentcrates.api.effect.EffectModel;

@NullMarked
public interface EffectEditor<T extends EffectModel> {

    ActionResult openEditor(Player player, EffectEditorContext<T> context);
}
