package su.nightexpress.excellentcrates.reward.feature.limit.editor.ui.menu.context;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.engine1.ui.menu.BackwardSupport;
import su.nightexpress.excellentcrates.api.reward.editor.RewardEditorHook;
import su.nightexpress.excellentcrates.api.reward.registry.RewardId;

@NullMarked
public record RewardLimitsAlternativeMenuContext(RewardId rewardId,
                                                 RewardEditorHook hook,
                                                 BackwardNavigator backwardNavigator) implements BackwardSupport {

}
