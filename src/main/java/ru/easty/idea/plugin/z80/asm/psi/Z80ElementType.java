package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.psi.tree.IElementType;
import ru.easty.idea.plugin.z80.asm.language.Z80Language;

public class Z80ElementType extends IElementType {
    public Z80ElementType(String debugName) {
        super(debugName, Z80Language.INSTANCE);
    }
}
