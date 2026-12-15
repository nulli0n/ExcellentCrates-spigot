package su.nightexpress.excellentcrates.effect.lang;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.locale.LocaleFiles;
import su.nightexpress.engine.locale.LocaleKey;
import su.nightexpress.engine.locale.LocaleNamespace;
import su.nightexpress.engine.locale.factory.LocalizedButtons;
import su.nightexpress.engine.locale.factory.LocalizedDialogBodies;
import su.nightexpress.engine.locale.factory.LocalizedLabels;
import su.nightexpress.engine.locale.factory.LocalizedMenuItems;
import su.nightexpress.engine.locale.factory.LocalizedMessages;
import su.nightexpress.engine.locale.type.LocalizedButton;
import su.nightexpress.engine.locale.type.LocalizedDialogBody;
import su.nightexpress.engine.locale.type.LocalizedLabel;
import su.nightexpress.engine.locale.type.LocalizedMenuItem;
import su.nightexpress.engine.locale.type.LocalizedMessage;
import su.nightexpress.excellentcrates.core.SharedPlaceholders;
import su.nightexpress.nightcore.util.placeholder.CommonPlaceholders;
import su.nightexpress.nightcore.util.text.night.wrapper.TagWrappers;

@NullMarked
public final class EffectLocale {

    public static final LocaleNamespace  ROOT     = new LocaleNamespace("effect");
    private static final LocaleNamespace MESSAGES = ROOT.childFile(LocaleFiles.MESSAGES);
    private static final LocaleNamespace UI       = ROOT.childFile(LocaleFiles.UI);

    public static final LocaleKey<LocalizedMessage> ERROR_NO_EFFECT_COMPONENT = MESSAGES.register(
        "error.no_effect_component", LocalizedMessages.chat(
            "Crate " + TagWrappers.RED.wrap(SharedPlaceholders.CRATE_NAME) + " has no effect component."
        )
    );

    public static final LocaleKey<LocalizedMenuItem> EXTENSION_BUTTON = UI.register(
        "extension.button",
        LocalizedMenuItems.item("Block Effects", builder -> builder
            .accentColor(TagWrappers.GRADIENT.with("#FF4500", "#FF8C00"))
            .appendCurrent("State", SharedPlaceholders.STATE)
            .br()
            .appendInfo(
                "Configure visual " + TagWrappers.ORANGE.wrap("particle effects") + " emitted",
                "by this crate's blocks in the world."
            )
            .br()
            .appendClick("Click to navigate")
            .build()
        )
    );

    public static final LocaleKey<LocalizedLabel> INVENTORY_EDITOR_TITLE = UI.register(
        "effect.component.editor.ui.inventory.component.title", LocalizedLabels.label(
            "Crate Editor • Block Effects"
        )
    );

    public static final LocaleKey<LocalizedMenuItem> INVENTORY_EDITOR_BUTTON_STATE = UI.register(
        "inventory.editor.button.state", LocalizedMenuItems.item("State", builder -> builder
            .appendCurrent("Current", SharedPlaceholders.STATE)
            .br()
            .appendInfo("Toggles the block effects feature.")
            .br()
            .appendClick("Click to toggle")
            .build()
        )
    );

    public static final LocaleKey<LocalizedMenuItem> INVENTORY_EDITOR_BUTTON_MODEL_SET = UI.register(
        "inventory.editor.button.model_set", LocalizedMenuItems.item("Effect Model", builder -> builder
            .appendCurrent("Current", SharedPlaceholders.NAME)
            .br()
            .appendInfo("Determines the visual appearance", "and particle styling of the effect.")
            .br()
            .appendClick("Click to change")
            .build()
        )
    );

    public static final LocaleKey<LocalizedMenuItem> INVENTORY_EDITOR_BUTTON_MODEL_UNSET = UI.register(
        "inventory.editor.button.model_unset", LocalizedMenuItems.item("Effect Model", builder -> builder
            .appendRawInfo(
                TagWrappers.RED.wrap("No model selected or the"),
                TagWrappers.RED.wrap("selected model is invalid.")
            )
            .br()
            .appendClick("Click to change")
            .build()
        )
    );

    public static final LocaleKey<LocalizedMenuItem> INVENTORY_EDITOR_BUTTON_SETTINGS = UI.register(
        "inventory.editor.button.settings", LocalizedMenuItems.item("Model Settings", builder -> builder
            .appendInfo("Opens the model settings for this effect.")
            .br()
            .appendClick("Click to open")
            .build()
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_MODEL_SELECT_TITLE = UI.register(
        "dialog.model.select.title", LocalizedLabels.label(
            TagWrappers.GOLD.and(TagWrappers.UNDERLINED).wrap("Select Effect Model")
        )
    );

    public static final LocaleKey<LocalizedDialogBody> DIALOG_MODEL_SELECT_BODY = UI.register(
        "dialog.model.select.body", LocalizedDialogBodies.body(
            "Select the desired " + TagWrappers.GOLD.wrap("effect model") + ".",
            "",
            "The selected model defines the overall visual style, motion, and particle composition."
        )
    );

    public static final LocaleKey<LocalizedButton> DIALOG_MODEL_SELECT_BUTTON_MODEL_UNSELECTED = UI.register(
        "dialog.model.select.button.model.unselected", LocalizedButtons.button(
            CommonPlaceholders.GENERIC_NAME, "Click to select."
        )
    );

    public static final LocaleKey<LocalizedButton> DIALOG_MODEL_SELECT_BUTTON_MODEL_SELECTED = UI.register(
        "dialog.model.select.button.model.selected", LocalizedButtons.button(
            TagWrappers.GREEN.and(TagWrappers.UNDERLINED).wrap(CommonPlaceholders.GENERIC_NAME),
            "This effect profile is currently selected."
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_MODEL_EDITOR_TITLE = UI.register(
        "dialog.model.editor.title", LocalizedLabels.label(
            TagWrappers.GOLD.and(TagWrappers.UNDERLINED).wrap("Effect Model Settings")
        )
    );

    public static final LocaleKey<LocalizedDialogBody> DIALOG_MODEL_EDITOR_BODY_MAIN = UI.register(
        "dialog.model.editor.body_main", LocalizedDialogBodies.body(
            "Edit the settings for the selected " + TagWrappers.GOLD.wrap("effect model") + ".",
            "",
            "For " + TagWrappers.GOLD.wrap("Particle fields") +
                ", you need a valid particle NBT string, which you can generate using online tools.",
            "A few examples: %s, %s".formatted(
                TagWrappers.GREEN.and(TagWrappers.UNDERLINED)
                    .wrap(TagWrappers.SHOW_TEXT.with("Click to navigate")
                        .wrap(TagWrappers.OPEN_URL.with("https://www.mc-craft.com/blog/en/particle-generator")
                            .wrap("MC-Craft.com"))),
                TagWrappers.GREEN.and(TagWrappers.UNDERLINED)
                    .wrap(TagWrappers.SHOW_TEXT.with("Click to navigate")
                        .wrap(TagWrappers.OPEN_URL.with("https://mccommand.net/particle")
                            .wrap("MCCommand.net")))
            )
        )
    );

    public static final LocaleKey<LocalizedDialogBody> DIALOG_MODEL_EDITOR_BODY_ERROR = UI.register(
        "dialog.model.editor.body_error", LocalizedDialogBodies.body(
            TagWrappers.RED.wrap(SharedPlaceholders.ERROR)
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_MODEL_EDITOR_INPUT_BASE_PARTICLE = UI.register(
        "dialog.model.editor.input.base_particle", LocalizedLabels.label(
            TagWrappers.SPRITE.apply("particles", "flame") + " Base Particle"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_SPAWN_OPTIONS_TITLE = UI.register(
        "dialog.spawn.options.title", LocalizedLabels.label(
            TagWrappers.GOLD.and(TagWrappers.UNDERLINED).wrap("Spawn Options")
        )
    );

    public static final LocaleKey<LocalizedDialogBody> DIALOG_SPAWN_OPTIONS_BODY = UI.register(
        "dialog.spawn.options.body", LocalizedDialogBodies.body(
            "Configure the particle spawn options for the selected " + TagWrappers.GOLD.wrap("effect model") + "."
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_SPAWN_OPTIONS_INPUT_COUNT = UI.register(
        "dialog.spawn.options.input.count", LocalizedLabels.label(
            "Count"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_SPAWN_OPTIONS_INPUT_SPREAD_X = UI.register(
        "dialog.spawn.options.input.spread_x", LocalizedLabels.label(
            "Spread X"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_SPAWN_OPTIONS_INPUT_SPREAD_Y = UI.register(
        "dialog.spawn.options.input.spread_y", LocalizedLabels.label(
            "Spread Y"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_SPAWN_OPTIONS_INPUT_SPREAD_Z = UI.register(
        "dialog.spawn.options.input.spread_z", LocalizedLabels.label(
            "Spread Z"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_SPAWN_OPTIONS_INPUT_SPEED = UI.register(
        "dialog.spawn.options.input.speed", LocalizedLabels.label(
            "Speed"
        )
    );

    private EffectLocale() {
    }
}
