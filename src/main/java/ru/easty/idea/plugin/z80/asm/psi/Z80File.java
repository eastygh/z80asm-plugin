package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.extapi.psi.PsiFileBase;
import com.intellij.openapi.fileTypes.FileType;
import com.intellij.psi.FileViewProvider;
import org.jetbrains.annotations.NotNull;
import ru.easty.idea.plugin.z80.asm.file.Z80FileType;
import ru.easty.idea.plugin.z80.asm.language.Z80Language;

public class Z80File extends PsiFileBase {
    public Z80File(@NotNull FileViewProvider viewProvider) {
        super(viewProvider, Z80Language.INSTANCE);
    }

    @Override
    public @NotNull FileType getFileType() {
        return Z80FileType.INSTANCE;
    }

    @Override
    public String toString() {
        return "Z80 Assembly File";
    }
}
