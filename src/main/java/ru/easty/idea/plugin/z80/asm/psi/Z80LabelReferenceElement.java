package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.extapi.psi.ASTWrapperPsiElement;
import com.intellij.lang.ASTNode;
import com.intellij.openapi.util.TextRange;
import com.intellij.psi.PsiReference;
import org.jetbrains.annotations.NotNull;

public class Z80LabelReferenceElement extends ASTWrapperPsiElement {

    public Z80LabelReferenceElement(@NotNull ASTNode node) {
        super(node);
    }

    @Override
    public PsiReference getReference() {
        String text = getText();
        if (text != null && !text.isEmpty()) {
            return new Z80LabelReference(this, new TextRange(0, text.length()));
        }
        return null;
    }

    @Override
    public PsiReference @NotNull [] getReferences() {
        PsiReference ref = getReference();
        return ref != null ? new PsiReference[]{ref} : PsiReference.EMPTY_ARRAY;
    }
}
