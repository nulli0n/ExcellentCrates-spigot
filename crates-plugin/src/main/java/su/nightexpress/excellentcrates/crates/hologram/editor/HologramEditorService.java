package su.nightexpress.excellentcrates.crates.hologram.editor;

import java.util.List;
import java.util.function.Function;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.data.CrateDirtyTracker;
import su.nightexpress.excellentcrates.api.crate.hologram.HologramSettings;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramComponent;
import su.nightexpress.excellentcrates.api.crate.hologram.component.HologramOffset;
import su.nightexpress.excellentcrates.core.SharedPlaceholders;
import su.nightexpress.excellentcrates.crates.hologram.HologramDisplayService;
import su.nightexpress.excellentcrates.crates.hologram.lang.HologramsLang;
import su.nightexpress.nightcore.core.config.CoreLang;

@NullMarked
public class HologramEditorService {

    private final CrateDirtyTracker      dirtyTracker;
    private final HologramDisplayService displayService;

    public HologramEditorService(CrateDirtyTracker dirtyTracker,
                                 HologramDisplayService displayService) {
        this.dirtyTracker = dirtyTracker;
        this.displayService = displayService;
    }

    private ActionResult modifyComponent(Crate crate, Function<HologramComponent, ActionResult> modifier) {
        HologramComponent component = crate.getComponentOrNull(CrateComponentKeys.HOLOGRAM);
        if (component == null) {
            return ActionResult.fail(HologramsLang.EDITOR_NO_COMPONENT);
        }

        ActionResult result = modifier.apply(component);
        if (result.success()) {
            this.displayService.rebuildHologram(crate);
            this.dirtyTracker.markDirty(crate);
        }

        return result;
    }

    public ActionResult setHologramEnabled(Crate crate, boolean enabled) {
        return modifyComponent(crate, component -> {
            component.setEnabled(enabled);
            return ActionResult.ok(HologramsLang.EDITOR_HOLOGRAM_TOGGLE, ctx -> ctx
                .with(SharedPlaceholders.STATE, () -> CoreLang.STATE_ENABLED_DISALBED.get(enabled))
            );
        });
    }

    public ActionResult setHologramText(Crate crate, List<String> lines) {
        return modifyComponent(crate, component -> {
            component.setText(lines);
            return ActionResult.ok(HologramsLang.EDITOR_HOLOGRAM_TEXT);
        });
    }

    public ActionResult setHologramOffset(Crate crate, HologramOffset offset) {
        return modifyComponent(crate, component -> {
            component.setOffset(offset);
            return ActionResult.ok(HologramsLang.EDITOR_HOLOGRAM_OFFSET);
        });
    }

    public ActionResult setHologramSettings(Crate crate, HologramSettings settings) {
        return modifyComponent(crate, component -> {
            component.setSettings(settings);
            return ActionResult.ok();
        });
    }
}
