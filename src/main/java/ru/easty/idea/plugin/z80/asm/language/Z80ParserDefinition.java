package ru.easty.idea.plugin.z80.asm.language;

import com.intellij.lang.ASTNode;
import com.intellij.lang.ParserDefinition;
import com.intellij.lang.PsiParser;
import com.intellij.lexer.Lexer;
import com.intellij.openapi.project.Project;
import com.intellij.psi.FileViewProvider;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.psi.tree.IFileElementType;
import com.intellij.psi.tree.TokenSet;
import org.jetbrains.annotations.NotNull;
import ru.easty.idea.plugin.z80.asm.lexer.Z80Lexer;
import ru.easty.idea.plugin.z80.asm.lexer.Z80TokenTypes;
import ru.easty.idea.plugin.z80.asm.psi.*;

public class Z80ParserDefinition implements ParserDefinition {

    public static final IFileElementType FILE = new IFileElementType(Z80Language.INSTANCE);

    public static final TokenSet COMMENTS = TokenSet.create(Z80TokenTypes.COMMENT);
    public static final TokenSet STRINGS = TokenSet.create(Z80TokenTypes.STRING);

    @Override
    public @NotNull Lexer createLexer(Project project) {
        return new Z80Lexer();
    }

    @Override
    public @NotNull PsiParser createParser(Project project) {
        return new Z80Parser();
    }

    @Override
    public @NotNull IFileElementType getFileNodeType() {
        return FILE;
    }

    @Override
    public @NotNull TokenSet getCommentTokens() {
        return COMMENTS;
    }

    @Override
    public @NotNull TokenSet getStringLiteralElements() {
        return STRINGS;
    }

    @Override
    public @NotNull PsiElement createElement(ASTNode node) {
        if (node.getElementType() == Z80ElementTypes.LABEL_DEFINITION) {
            return new Z80LabelDefinitionImpl(node);
        }
        if (node.getElementType() == Z80ElementTypes.LABEL_REFERENCE) {
            return new Z80LabelReferenceElement(node);
        }
        return new Z80PsiElement(node);
    }

    @Override
    public @NotNull PsiFile createFile(@NotNull FileViewProvider viewProvider) {
        return new Z80File(viewProvider);
    }
}
