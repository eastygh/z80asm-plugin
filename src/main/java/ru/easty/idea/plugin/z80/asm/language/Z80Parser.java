package ru.easty.idea.plugin.z80.asm.language;

import com.intellij.lang.ASTNode;
import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiParser;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
import ru.easty.idea.plugin.z80.asm.lexer.Z80TokenTypes;
import ru.easty.idea.plugin.z80.asm.psi.Z80ElementTypes;

public class Z80Parser implements PsiParser {
    @Override
    public @NotNull ASTNode parse(@NotNull IElementType root, @NotNull PsiBuilder builder) {
        PsiBuilder.Marker rootMarker = builder.mark();

        while (!builder.eof()) {
            parseLine(builder);
        }

        rootMarker.done(root);
        return builder.getTreeBuilt();
    }

    private void parseLine(PsiBuilder builder) {
        IElementType tokenType = builder.getTokenType();

        // Skip whitespace and newlines
        if (tokenType == Z80TokenTypes.WHITE_SPACE || tokenType == Z80TokenTypes.EOL) {
            builder.advanceLexer();
            return;
        }

        // Skip comments
        if (tokenType == Z80TokenTypes.COMMENT) {
            builder.advanceLexer();
            return;
        }

        // Check for label definition
        if (tokenType == Z80TokenTypes.LABEL) {
            PsiBuilder.Marker labelMarker = builder.mark();
            builder.advanceLexer(); // consume label

            // Consume colon if present
            if (builder.getTokenType() == Z80TokenTypes.COLON) {
                builder.advanceLexer();
            }

            labelMarker.done(Z80ElementTypes.LABEL_DEFINITION);

            // Continue parsing the rest of the line
            parseRestOfLine(builder);
            return;
        }

        // Parse instruction or other content
        parseRestOfLine(builder);
    }

    private void parseRestOfLine(PsiBuilder builder) {
        while (!builder.eof()) {
            IElementType tokenType = builder.getTokenType();

            if (tokenType == Z80TokenTypes.EOL) {
                builder.advanceLexer();
                return;
            }

            if (tokenType == Z80TokenTypes.COMMENT) {
                builder.advanceLexer();
                continue;
            }

            // Mark identifier as potential label reference
            if (tokenType == Z80TokenTypes.IDENTIFIER) {
                PsiBuilder.Marker refMarker = builder.mark();
                builder.advanceLexer();
                refMarker.done(Z80ElementTypes.LABEL_REFERENCE);
                continue;
            }

            builder.advanceLexer();
        }
    }
}
