package su.nightexpress.excellentcrates.crates.editor.ui;

import java.util.Set;
import java.util.stream.Collectors;

import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.excellentcrates.api.crate.editor.EditableCrateReference;
import su.nightexpress.excellentcrates.api.crate.registry.CrateRegistry;
import su.nightexpress.excellentcrates.crates.editor.CrateEditorService;
import su.nightexpress.excellentcrates.crates.editor.ui.menu.context.CrateBrowseMenuContext;

@NullMarked
public class CrateEditorContextProvider {

    private final CrateRegistry      crateRegistry;
    private final CrateEditorService editorService;

    public CrateEditorContextProvider(CrateRegistry crateRegistry, CrateEditorService editorService) {
        this.crateRegistry = crateRegistry;
        this.editorService = editorService;
    }

    public CrateBrowseMenuContext crateBrowseMenuContext(BackwardNavigator navigator) {
        Set<EditableCrateReference> crateRefs = crateRegistry.values()
            .stream()
            .map(this.crateRegistry::createReference)
            .map(this.editorService::editable)
            .collect(Collectors.toSet());

        return new CrateBrowseMenuContext(crateRefs, navigator);
    }
}
