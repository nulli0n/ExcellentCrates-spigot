package su.nightexpress.excellentcrates.integration.packetevents.lang;

import org.bukkit.entity.Display.Billboard;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.locale.LocaleFiles;
import su.nightexpress.engine.locale.LocaleKey;
import su.nightexpress.engine.locale.LocaleNamespace;
import su.nightexpress.engine.locale.factory.LocalizedDialogBodies;
import su.nightexpress.engine.locale.factory.LocalizedEnums;
import su.nightexpress.engine.locale.factory.LocalizedLabels;
import su.nightexpress.engine.locale.type.LocalizedDialogBody;
import su.nightexpress.engine.locale.type.LocalizedEnum;
import su.nightexpress.engine.locale.type.LocalizedLabel;
import su.nightexpress.nightcore.util.text.night.wrapper.TagWrappers;

@NullMarked
public final class PacketHologramLang {

    public static final LocaleNamespace  ROOT  = new LocaleNamespace("extension.packetevents");
    private static final LocaleNamespace UI    = ROOT.childFile(LocaleFiles.UI);
    private static final LocaleNamespace ENUMS = ROOT.childFile(LocaleFiles.ENUMS);

    public static final LocaleKey<LocalizedEnum<Billboard>> ENUM_BILLBOARD = ENUMS.register(
        "billboard", LocalizedEnums.of(Billboard.class)
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_HOLOGRAM_SETTINGS_TITLE = UI.register(
        "dialog.hologram_settings.title", LocalizedLabels.label(
            TagWrappers.GOLD.and(TagWrappers.UNDERLINED).wrap("Hologram Settings")
        )
    );

    public static final LocaleKey<LocalizedDialogBody> DIALOG_HOLOGRAM_SETTINGS_BODY = UI.register(
        "dialog.hologram_settings.body", LocalizedDialogBodies.body(
            "Adjust the hologram settings as needed."
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_HOLOGRAM_SETTINGS_INPUT_BILLBOARD = UI.register(
        "dialog.hologram_settings.input.billboard", LocalizedLabels.label(
            "Billboard"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_HOLOGRAM_SETTINGS_INPUT_SHADOW = UI.register(
        "dialog.hologram_settings.input.shadow", LocalizedLabels.label(
            "Shadow"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_HOLOGRAM_SETTINGS_INPUT_SEE_THROUGH = UI.register(
        "dialog.hologram_settings.input.see_through", LocalizedLabels.label(
            "See Through"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_HOLOGRAM_SETTINGS_INPUT_SCALE = UI.register(
        "dialog.hologram_settings.input.scale", LocalizedLabels.label(
            "Scale"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_HOLOGRAM_SETTINGS_INPUT_LINE_WIDTH = UI.register(
        "dialog.hologram_settings.input.line_width", LocalizedLabels.label(
            "Line Width"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_HOLOGRAM_SETTINGS_INPUT_TEXT_OPACITY = UI.register(
        "dialog.hologram_settings.input.text_opacity", LocalizedLabels.label(
            "Text Opacity"
        )
    );

    public static final LocaleKey<LocalizedLabel> DIALOG_HOLOGRAM_SETTINGS_INPUT_BACKGROUND_COLOR = UI.register(
        "dialog.hologram_settings.input.background_color", LocalizedLabels.label(
            "Background Color (R, G, B, A)"
        )
    );

    private PacketHologramLang() {
    }
}
