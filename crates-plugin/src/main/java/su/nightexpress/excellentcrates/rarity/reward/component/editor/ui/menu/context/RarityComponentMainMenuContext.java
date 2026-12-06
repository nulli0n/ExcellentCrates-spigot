package su.nightexpress.excellentcrates.rarity.reward.component.editor.ui.menu.context;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.engine1.ui.menu.BackwardSupport;
import su.nightexpress.excellentcrates.api.reward.editor.RewardEditorHook;
import su.nightexpress.excellentcrates.api.reward.registry.RewardReference;

@NullMarked
public record RarityComponentMainMenuContext(RewardReference rewardRef,
                                             RewardEditorHook hook,
                                             BackwardNavigator backwardNavigator) implements BackwardSupport {

}
