package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.openapi.util.TextRange;
import com.intellij.patterns.PlatformPatterns;
import com.intellij.psi.*;
import com.intellij.util.ProcessingContext;
import org.jetbrains.annotations.NotNull;
import ru.easty.idea.plugin.z80.asm.language.Z80Language;
import ru.easty.idea.plugin.z80.asm.lexer.Z80TokenTypes;

public class Z80ReferenceContributor extends PsiReferenceContributor {

    @Override
    public void registerReferenceProviders(@NotNull PsiReferenceRegistrar registrar) {
        registrar.registerReferenceProvider(
                PlatformPatterns.psiElement().withLanguage(Z80Language.INSTANCE),
                new PsiReferenceProvider() {
                    @Override
                    public PsiReference @NotNull [] getReferencesByElement(
                            @NotNull PsiElement element,
                            @NotNull ProcessingContext context) {

                        if (element.getNode().getElementType() == Z80TokenTypes.IDENTIFIER) {
                            String text = element.getText();
                            if (text != null && !text.isEmpty()) {
                                return new PsiReference[]{
                                    new Z80LabelReference(element, new TextRange(0, text.length()))
                                };
                            }
                        }
                        return PsiReference.EMPTY_ARRAY;
                    }
                }
        );
    }
}
