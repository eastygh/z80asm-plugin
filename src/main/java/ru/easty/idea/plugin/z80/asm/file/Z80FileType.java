package ru.easty.idea.plugin.z80.asm.file;

import com.intellij.openapi.fileTypes.LanguageFileType;
import com.intellij.openapi.util.NlsContexts;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;
import ru.easty.idea.plugin.z80.asm.language.Z80Language;

import javax.swing.*;

public class Z80FileType extends LanguageFileType {
    public static final Z80FileType INSTANCE = new Z80FileType();

    private Z80FileType() {
        super(Z80Language.INSTANCE);
    }

    @Override
    public @NonNls @NotNull String getName() {
        return "Z80 Assembly";
    }

    @Override
    public @NlsContexts.Label @NotNull String getDescription() {
        return "Z80 assembly language file";
    }

    @Override
    public @NotNull String getDefaultExtension() {
        return "asm";
    }

    @Override
    public Icon getIcon() {
        return Z80Icons.FILE;
    }
}
