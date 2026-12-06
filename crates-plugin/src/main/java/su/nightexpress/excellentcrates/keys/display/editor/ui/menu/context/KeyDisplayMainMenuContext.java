package su.nightexpress.excellentcrates.keys.display.editor.ui.menu.context;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.engine1.ui.menu.BackwardSupport;
import su.nightexpress.excellentcrates.api.key.editor.KeyEditorHook;

@NullMarked
public record KeyDisplayMainMenuContext(Identifier keyId,
                                        KeyEditorHook hook,
                                        BackwardNavigator backwardNavigator) implements BackwardSupport {

}
