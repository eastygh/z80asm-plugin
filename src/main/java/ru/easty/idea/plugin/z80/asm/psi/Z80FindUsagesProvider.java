package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.lang.cacheBuilder.DefaultWordsScanner;
import com.intellij.lang.cacheBuilder.WordsScanner;
import com.intellij.lang.findUsages.FindUsagesProvider;
import com.intellij.psi.PsiElement;
import com.intellij.psi.tree.TokenSet;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.easty.idea.plugin.z80.asm.lexer.Z80Lexer;
import ru.easty.idea.plugin.z80.asm.lexer.Z80TokenTypes;

public class Z80FindUsagesProvider implements FindUsagesProvider {

    @Override
    public @Nullable WordsScanner getWordsScanner() {
        return new DefaultWordsScanner(
                new Z80Lexer(),
                TokenSet.create(Z80TokenTypes.LABEL, Z80TokenTypes.IDENTIFIER),
                TokenSet.create(Z80TokenTypes.COMMENT),
                TokenSet.create(Z80TokenTypes.STRING, Z80TokenTypes.NUMBER)
        );
    }

    @Override
    public boolean canFindUsagesFor(@NotNull PsiElement psiElement) {
        return psiElement instanceof Z80LabelDefinition ||
               psiElement instanceof Z80LabelReferenceElement;
    }

    @Override
    public @Nullable @NonNls String getHelpId(@NotNull PsiElement psiElement) {
        return null;
    }

    @Override
    public @Nls @NotNull String getType(@NotNull PsiElement element) {
        if (element instanceof Z80LabelDefinition) {
            return "label";
        }
        if (element instanceof Z80LabelReferenceElement) {
            return "label reference";
        }
        return "element";
    }

    @Override
    public @Nls @NotNull String getDescriptiveName(@NotNull PsiElement element) {
        if (element instanceof Z80LabelDefinition) {
            String name = ((Z80LabelDefinition) element).getLabelName();
            return name != null ? name : "";
        }
        if (element instanceof Z80LabelReferenceElement) {
            return element.getText();
        }
        return "";
    }

    @Override
    public @Nls @NotNull String getNodeText(@NotNull PsiElement element, boolean useFullName) {
        if (element instanceof Z80LabelDefinition) {
            String name = ((Z80LabelDefinition) element).getLabelName();
            return name != null ? name + ":" : "";
        }
        if (element instanceof Z80LabelReferenceElement) {
            return element.getText();
        }
        return element.getText();
    }
}
