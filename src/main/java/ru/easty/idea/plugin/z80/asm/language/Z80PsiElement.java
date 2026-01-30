package ru.easty.idea.plugin.z80.asm.language;

import com.intellij.extapi.psi.ASTWrapperPsiElement;
import com.intellij.lang.ASTNode;
import org.jetbrains.annotations.NotNull;

public class Z80PsiElement extends ASTWrapperPsiElement {
    public Z80PsiElement(@NotNull ASTNode node) {
        super(node);
    }
}
