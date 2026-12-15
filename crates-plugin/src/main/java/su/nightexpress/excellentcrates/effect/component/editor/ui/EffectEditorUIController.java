package su.nightexpress.excellentcrates.effect.component.editor.ui;

import java.util.function.Consumer;
import java.util.function.Function;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import su.nightexpress.engine.bukkit.particle.ParticleSpawnOptions;
import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.engine.id.Identifier;
import su.nightexpress.engine1.action.ActionResult;
import su.nightexpress.engine1.ui.CoreUIService;
import su.nightexpress.engine1.ui.menu.BackwardNavigator;
import su.nightexpress.excellentcrates.api.crate.Crate;
import su.nightexpress.excellentcrates.api.crate.component.CrateComponentKeys;
import su.nightexpress.excellentcrates.api.crate.dispatcher.CrateMessageDispatcher;
import su.nightexpress.excellentcrates.api.crate.editor.EditableCrateReference;
import su.nightexpress.excellentcrates.api.effect.EffectDescriptor;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.api.effect.EffectType;
import su.nightexpress.excellentcrates.api.effect.crate.EffectComponent;
import su.nightexpress.excellentcrates.api.effect.editor.EffectEditor;
import su.nightexpress.excellentcrates.api.effect.editor.EffectEditorContext;
import su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.context.EffectModelSelectDialogContext;
import su.nightexpress.excellentcrates.effect.component.editor.ui.dialog.context.EffectSpawnOptionsDialogContext;
import su.nightexpress.excellentcrates.effect.component.editor.ui.menu.context.EffectEditorMenuContext;
import su.nightexpress.excellentcrates.effect.lang.EffectsLang;

@NullMarked
public class EffectEditorUIController {

    private static final Logger LOGGER = LoggerFactory.getLogger(EffectEditorUIController.class);

    private final CoreUIService               coreUI;
    private final CrateMessageDispatcher      dispatcher;
    private final EffectEditorContextProvider contextProvider;

    public EffectEditorUIController(CoreUIService coreUI,
                                    CrateMessageDispatcher dispatcher,
                                    EffectEditorContextProvider contextProvider) {
        this.coreUI = coreUI;
        this.dispatcher = dispatcher;
        this.contextProvider = contextProvider;
    }

    private boolean editComponent(Player player,
                                  EditableCrateReference crateRef,
                                  Function<EffectComponent, ActionResult> editor) {
        ActionResult result = crateRef.edit(crate -> {
            EffectComponent component = crate.getComponentOrNull(CrateComponentKeys.EFFECT);
            if (component == null) {
                return ActionResult.fail(EffectsLang.GENERIC_NO_EFFECT_COMPONENT);
            }

            return editor.apply(component);
        });

        Crate crate = crateRef.get();
        if (crate != null) {
            return this.dispatcher.handleFeedback(player, crate, result);
        }

        return false;
    }

    public void openEffectEditor(Player player, EditableCrateReference crateRef, BackwardNavigator navigator) {
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        EffectComponent component = crate.getComponentOrNull(CrateComponentKeys.EFFECT);
        if (component == null) {
            player.closeInventory();
            return;
        }

        EffectEditorMenuContext context = this.contextProvider.createEditorMenuContext(crateRef, component, navigator);

        ActionResult result = this.coreUI.openMenu(player, EffectEditorUIKeys.MENU_EDITOR, context);

        this.dispatcher.handleFeedback(player, crate, result);
    }

    public void openEffectModelSelectDialog(Player player,
                                            EditableCrateReference crateRef,
                                            @Nullable Identifier currentTypeId,
                                            Runnable refreshUI) {
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        Consumer<EffectDescriptor<?>> onSelect = descriptor -> {
            boolean result = this.editComponent(player, crateRef, component -> {
                ParticleSpec oldBaseParticle = component.getModel().getBaseParticle();
                component.setModel(descriptor.createWithBaseParticle(oldBaseParticle));
                return ActionResult.ok();
            });
            if (result) {
                refreshUI.run();
            }
        };

        EffectModelSelectDialogContext context = this.contextProvider.createModelSelectDialogContext(
            currentTypeId,
            onSelect
        );

        ActionResult result = this.coreUI.showDialog(player, EffectEditorUIKeys.DIALOG_MODEL_SELECT, context, null);
        this.dispatcher.handleFeedback(player, crate, result);
    }

    public void openSpawnOptionsDialog(Player player,
                                       EditableCrateReference crateRef,
                                       Consumer<ParticleSpawnOptions> onSubmit) {
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        EffectComponent component = crate.getComponentOrNull(CrateComponentKeys.EFFECT);
        if (component == null) {
            player.closeInventory();
            return;
        }

        ParticleSpawnOptions currentOptions = component.getParticleSpawnOptions();

        EffectSpawnOptionsDialogContext dgContext = new EffectSpawnOptionsDialogContext(currentOptions, onSubmit);

        ActionResult result = this.coreUI.showDialog(player, EffectEditorUIKeys.DIALOG_SPAWN_OPTIONS, dgContext, null);
        this.dispatcher.handleFeedback(player, crate, result);
    }

    public boolean handleToggleClick(Player player, EditableCrateReference crateRef, boolean newState) {
        return this.editComponent(player, crateRef, component -> {
            component.setEnabled(newState);
            return ActionResult.ok();
        });
    }

    public void handleModelClick(Player player, EffectEditorMenuContext context) {
        EditableCrateReference crateRef = context.crateRef();
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        EffectDescriptor<?> descriptor = context.descriptor();
        Identifier currentTypeId = descriptor == null ? null : descriptor.id();
        Runnable refreshUI = () -> this.openEffectEditor(player, crateRef, context.backwardNavigator());

        this.openEffectModelSelectDialog(player, crateRef, currentTypeId, refreshUI);
    }

    public void handleModelEditClick(Player player, EffectEditorMenuContext context) {
        EditableCrateReference crateRef = context.crateRef();
        EffectDescriptor<?> descriptor = context.descriptor();
        if (descriptor == null) {
            return;
        }

        Runnable refreshUI = () -> this.openEffectEditor(player, crateRef, context.backwardNavigator());

        this.openEffectModelEditDialog(player, crateRef, descriptor, refreshUI);
    }

    public void handleSpawnOptionsClick(Player player, EffectEditorMenuContext context) {
        EditableCrateReference crateRef = context.crateRef();
        BackwardNavigator navigator = context.backwardNavigator();

        this.openSpawnOptionsDialog(player, crateRef, newOptions -> {
            boolean success = this.editComponent(player, crateRef, component -> {
                component.setParticleSpawnOptions(newOptions);
                return ActionResult.ok();
            });
            if (success) {
                this.openEffectEditor(player, crateRef, navigator);
            }
        });
    }

    private <T extends EffectModel> void openEffectModelEditDialog(Player player,
                                                                   EditableCrateReference crateRef,
                                                                   EffectDescriptor<T> descriptor,
                                                                   Runnable refreshUI) {
        Crate crate = crateRef.get();
        if (crate == null) {
            player.closeInventory();
            return;
        }

        EffectComponent component = crate.getComponentOrNull(CrateComponentKeys.EFFECT);
        if (component == null) {
            player.closeInventory();
            return;
        }

        EffectModel model = component.getModel();

        T currentModel;
        EffectType<T> type = descriptor.type();
        Class<T> modelClass = type.type();
        if (modelClass.isInstance(model)) {
            currentModel = modelClass.cast(model);
        }
        else {
            LOGGER.error("Effect model is not of the expected type: {}", modelClass.getName());
            currentModel = descriptor.createWithBaseParticle(model.getBaseParticle());
        }

        Consumer<T> onSubmit = newModel -> {
            boolean success = this.editComponent(player, crateRef, freshComponent -> {
                freshComponent.setModel(newModel);
                return ActionResult.ok();
            });
            if (success) {
                refreshUI.run();
            }
        };

        EffectEditor<T> editor = descriptor.editor();
        EffectEditorContext<T> editorContext = new EffectEditorContext<>(currentModel, onSubmit);

        ActionResult result = editor.openEditor(player, editorContext);

        this.dispatcher.handleFeedback(player, crate, result);
    }
}
