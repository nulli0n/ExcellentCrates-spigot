package su.nightexpress.excellentcrates.reward.editor.sort;

import java.util.Comparator;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine.text.StringReference;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.reward.Reward;
import su.nightexpress.excellentcrates.api.reward.editor.RewardSorter;
import su.nightexpress.excellentcrates.reward.editor.lang.RewardEditorLang;

@NullMarked
public class RewardIdSorter implements RewardSorter {

    private static final Identifier ID = new Identifier("reward_id");

    @Override
    public Comparator<Reward> getComparator(Crate crate) {
        return Comparator.comparing(reward -> reward.rawId().value());
    }

    @Override
    public StringReference getName() {
        return RewardEditorLang.SORTER_ID::text;
    }

    @Override
    public Identifier getId() {
        return ID;
    }
}
