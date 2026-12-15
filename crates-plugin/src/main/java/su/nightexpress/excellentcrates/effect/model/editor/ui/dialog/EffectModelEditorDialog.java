package su.nightexpress.excellentcrates.effect.model.editor.ui.dialog;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

import su.nightexpress.engine.bukkit.particle.ParticleInputNormalizer;
import su.nightexpress.engine.bukkit.particle.ParticleParseResult;
import su.nightexpress.engine.bukkit.particle.ParticleParser;
import su.nightexpress.engine.bukkit.particle.ParticleSpec;
import su.nightexpress.excellentcrates.api.effect.EffectModel;
import su.nightexpress.excellentcrates.core.SharedPlaceholders;
import su.nightexpress.excellentcrates.effect.lang.EffectLocale;
import su.nightexpress.excellentcrates.effect.model.editor.DefaultModelEditorDecorator;
import su.nightexpress.excellentcrates.effect.model.editor.ui.dialog.context.EffectModelEditorDialogContext;
import su.nightexpress.nightcore.bridge.dialog.wrap.WrappedDialog;
import su.nightexpress.nightcore.bridge.dialog.wrap.base.WrappedDialogAfterAction;
import su.nightexpress.nightcore.bridge.dialog.wrap.body.WrappedDialogBody;
import su.nightexpress.nightcore.bridge.dialog.wrap.input.WrappedDialogInput;
import su.nightexpress.nightcore.ui.dialog.Dialogs;
import su.nightexpress.nightcore.ui.dialog.build.DialogActions;
import su.nightexpress.nightcore.ui.dialog.build.DialogBases;
import su.nightexpress.nightcore.ui.dialog.build.DialogBodies;
import su.nightexpress.nightcore.ui.dialog.build.DialogButtons;
import su.nightexpress.nightcore.ui.dialog.build.DialogInputs;
import su.nightexpress.nightcore.ui.dialog.build.DialogTypes;
import su.nightexpress.nightcore.ui.dialog.wrap.Dialog;
import su.nightexpress.nightcore.util.placeholder.PlaceholderContext;

@NullMarked
public class EffectModelEditorDialog extends Dialog<EffectModelEditorDialogContext<?>> {

    private static final String KEY_BASE_PARTICLE = "base_particle";

    private final ParticleParser parser;

    public EffectModelEditorDialog(ParticleParser parser) {
        super();
        this.parser = parser;
    }

    @Override
    public WrappedDialog create(Player player, EffectModelEditorDialogContext<?> context) {
        return this.recreate(player, context);
    }

    public <T extends EffectModel> WrappedDialog recreate(Player player, EffectModelEditorDialogContext<T> context) {
        T currentModel = context.currentModel();
        DefaultModelEditorDecorator<T> editor = context.decorator();
        ParticleSpec baseParticle = currentModel.getBaseParticle();
        String baseSerialized = baseParticle.serialized();
        String error = context.error();

        List<WrappedDialogInput> inputs = new ArrayList<>();
        List<WrappedDialogBody> bodies = new ArrayList<>();

        inputs.add(DialogInputs.text(KEY_BASE_PARTICLE, EffectLocale.DIALOG_MODEL_EDITOR_INPUT_BASE_PARTICLE)
            .initial(baseSerialized)
            .maxLength(2048)
            .width(360)
            .build()
        );
        inputs.addAll(editor.createInputs(currentModel));

        bodies.add(DialogBodies.plain(EffectLocale.DIALOG_MODEL_EDITOR_BODY_MAIN).build());

        if (error != null && !error.isEmpty()) {
            bodies.add(DialogBodies.plain(EffectLocale.DIALOG_MODEL_EDITOR_BODY_ERROR)
                .placeholders(PlaceholderContext.builder()
                    .with(SharedPlaceholders.ERROR, () -> error)
                    .build()
                )
                .build()
            );
        }

        return Dialogs.create(builder -> {
            builder.base(DialogBases.builder(EffectLocale.DIALOG_MODEL_EDITOR_TITLE)
                .body(bodies)
                .afterAction(WrappedDialogAfterAction.NONE)
                .inputs(inputs)
                .build()
            );

            builder.type(DialogTypes.confirmation(DialogButtons.confirm(), DialogButtons.cancel()));

            builder.handleResponse(DialogActions.CANCEL, (viewer, identifier, nbtHolder) -> {
                viewer.close();
            });

            builder.handleResponse(DialogActions.CONFIRM, (viewer, identifier, nbtHolder) -> {
                if (nbtHolder == null) return;

                String rawNbt = nbtHolder.getText(KEY_BASE_PARTICLE, baseSerialized);
                String normalized = ParticleInputNormalizer.normalizeForParticle(baseParticle.particle(), rawNbt);
                ParticleParseResult result = this.parser.tryParse(normalized);

                switch (result) {
                    case ParticleParseResult.Success success -> {
                        viewer.close();
                        currentModel.setBaseParticle(success.spec());
                        editor.writeFields(currentModel, nbtHolder);
                        context.onSubmit().accept(currentModel);
                    }
                    case ParticleParseResult.Failure failure -> {
                        context.onError().accept(failure.message());
                    }
                }
            });
        });
    }
}
