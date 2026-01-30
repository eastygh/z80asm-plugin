package ru.easty.idea.plugin.z80.asm.language;

import com.intellij.lang.Language;

public class Z80Language extends Language {
    public static final Z80Language INSTANCE = new Z80Language();

    private Z80Language() {
        super("Z80");
    }
}
