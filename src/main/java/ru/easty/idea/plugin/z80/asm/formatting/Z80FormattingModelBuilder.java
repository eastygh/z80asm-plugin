package ru.easty.idea.plugin.z80.asm.formatting;

import com.intellij.formatting.*;
import com.intellij.psi.codeStyle.CodeStyleSettings;
import com.intellij.psi.codeStyle.CommonCodeStyleSettings;
import org.jetbrains.annotations.NotNull;
import ru.easty.idea.plugin.z80.asm.language.Z80Language;

public class Z80FormattingModelBuilder implements FormattingModelBuilder {

    @Override
    public @NotNull FormattingModel createModel(@NotNull FormattingContext formattingContext) {
        CodeStyleSettings settings = formattingContext.getCodeStyleSettings();
        CommonCodeStyleSettings.IndentOptions indentOptions = settings.getIndentOptions(formattingContext.getContainingFile().getFileType());
        SpacingBuilder spacingBuilder = createSpacingBuilder(settings);

        Z80Block rootBlock = new Z80Block(
                formattingContext.getNode(),
                Wrap.createWrap(WrapType.NONE, false),
                null,
                spacingBuilder,
                indentOptions
        );

        return FormattingModelProvider.createFormattingModelForPsiFile(
                formattingContext.getContainingFile(),
                rootBlock,
                settings
        );
    }

    private static SpacingBuilder createSpacingBuilder(CodeStyleSettings settings) {
        return new SpacingBuilder(settings, Z80Language.INSTANCE);
    }
}
