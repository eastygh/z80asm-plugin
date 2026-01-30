package ru.easty.idea.plugin.z80.asm.lexer;

import com.intellij.psi.tree.IElementType;
import ru.easty.idea.plugin.z80.asm.language.Z80Language;

public class Z80TokenType extends IElementType {
    public Z80TokenType(String debugName) {
        super(debugName, Z80Language.INSTANCE);
    }

    @Override
    public String toString() {
        return "Z80TokenType." + super.toString();
    }
}
