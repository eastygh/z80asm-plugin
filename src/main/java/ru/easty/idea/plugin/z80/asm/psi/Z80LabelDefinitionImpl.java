package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.extapi.psi.ASTWrapperPsiElement;
import com.intellij.lang.ASTNode;
import com.intellij.navigation.ItemPresentation;
import com.intellij.psi.PsiElement;
import com.intellij.psi.search.LocalSearchScope;
import com.intellij.psi.search.SearchScope;
import com.intellij.util.IncorrectOperationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.easty.idea.plugin.z80.asm.file.Z80Icons;
import ru.easty.idea.plugin.z80.asm.lexer.Z80TokenTypes;

import javax.swing.*;

public class Z80LabelDefinitionImpl extends ASTWrapperPsiElement implements Z80LabelDefinition {

    public Z80LabelDefinitionImpl(@NotNull ASTNode node) {
        super(node);
    }

    @Override
    public String getLabelName() {
        ASTNode labelNode = getNode().findChildByType(Z80TokenTypes.LABEL);
        if (labelNode != null) {
            return labelNode.getText();
        }
        return null;
    }

    @Override
    public String getName() {
        return getLabelName();
    }

    @Override
    public PsiElement setName(@NotNull String name) throws IncorrectOperationException {
        // TODO: Implement rename refactoring
        return this;
    }

    @Override
    public @Nullable PsiElement getNameIdentifier() {
        ASTNode labelNode = getNode().findChildByType(Z80TokenTypes.LABEL);
        return labelNode != null ? labelNode.getPsi() : null;
    }

    @Override
    public @NotNull SearchScope getUseScope() {
        return new LocalSearchScope(getContainingFile());
    }

    @Override
    public ItemPresentation getPresentation() {
        return new ItemPresentation() {
            @Override
            public @Nullable String getPresentableText() {
                return getLabelName();
            }

            @Override
            public @Nullable String getLocationString() {
                return getContainingFile() != null ? getContainingFile().getName() : null;
            }

            @Override
            public @NotNull Icon getIcon(boolean unused) {
                return Z80Icons.FILE;
            }
        };
    }
}
