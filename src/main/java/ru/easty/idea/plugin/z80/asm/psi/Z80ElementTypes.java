package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.psi.tree.IElementType;

public interface Z80ElementTypes {
    IElementType LINE = new Z80ElementType("LINE");
    IElementType LABEL_DEFINITION = new Z80ElementType("LABEL_DEFINITION");
    IElementType INSTRUCTION = new Z80ElementType("INSTRUCTION");
    IElementType OPERAND = new Z80ElementType("OPERAND");
    IElementType LABEL_REFERENCE = new Z80ElementType("LABEL_REFERENCE");
}
