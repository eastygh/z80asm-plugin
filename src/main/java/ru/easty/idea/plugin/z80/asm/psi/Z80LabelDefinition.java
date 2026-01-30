package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiNameIdentifierOwner;

public interface Z80LabelDefinition extends PsiNameIdentifierOwner {
    String getLabelName();
}
