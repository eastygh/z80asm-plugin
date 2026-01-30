package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.psi.PsiElement;
import com.intellij.usages.impl.rules.UsageType;
import com.intellij.usages.impl.rules.UsageTypeProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Z80UsageTypeProvider implements UsageTypeProvider {

    private static final UsageType LABEL_USAGE = new UsageType(() -> "Label reference");
    private static final UsageType JUMP_TARGET = new UsageType(() -> "Jump target");
    private static final UsageType CALL_TARGET = new UsageType(() -> "Call target");

    @Override
    public @Nullable UsageType getUsageType(@NotNull PsiElement element) {
        if (element instanceof Z80LabelReferenceElement) {
            // Check parent context to determine usage type
            PsiElement parent = element.getParent();
            if (parent != null) {
                String parentText = parent.getText().toUpperCase();
                if (parentText.contains("JP") || parentText.contains("JR") || parentText.contains("DJNZ")) {
                    return JUMP_TARGET;
                }
                if (parentText.contains("CALL")) {
                    return CALL_TARGET;
                }
            }
            return LABEL_USAGE;
        }
        return null;
    }
}
