package ru.easty.idea.plugin.z80.asm.formatting;

import com.intellij.lang.Language;
import com.intellij.openapi.editor.Editor;
import com.intellij.openapi.project.Project;
import com.intellij.psi.codeStyle.lineIndent.LineIndentProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.easty.idea.plugin.z80.asm.language.Z80Language;

public class Z80LineIndentProvider implements LineIndentProvider {

    // Standard Z80 assembly indent (8 spaces for instructions)
    private static final String INSTRUCTION_INDENT = "        "; // 8 spaces

    @Override
    public @Nullable String getLineIndent(@NotNull Project project,
                                           @NotNull Editor editor,
                                           @Nullable Language language,
                                           int offset) {
        if (language != Z80Language.INSTANCE) {
            return null;
        }

        var document = editor.getDocument();
        int lineNumber = document.getLineNumber(offset);

        if (lineNumber == 0) {
            return INSTRUCTION_INDENT;
        }

        // Get previous line
        int prevLineStart = document.getLineStartOffset(lineNumber - 1);
        int prevLineEnd = document.getLineEndOffset(lineNumber - 1);
        String prevLine = document.getText().substring(prevLineStart, prevLineEnd);
        String trimmedPrevLine = prevLine.trim();

        // If previous line is empty or comment only at column 0
        if (trimmedPrevLine.isEmpty()) {
            return null;
        }

        // Comment-only line starting at column 0 (like section headers)
        if (trimmedPrevLine.startsWith(";") && !prevLine.startsWith(" ") && !prevLine.startsWith("\t")) {
            return null;
        }

        // If previous line is a label (starts at column 0 and contains :)
        if (!prevLine.startsWith(" ") && !prevLine.startsWith("\t") && trimmedPrevLine.contains(":")) {
            // Check if label has instruction on same line
            int colonPos = trimmedPrevLine.indexOf(':');
            String afterColon = trimmedPrevLine.substring(colonPos + 1).trim();
            if (afterColon.isEmpty() || afterColon.startsWith(";")) {
                // Label only, next line should be indented for instruction
                return INSTRUCTION_INDENT;
            }
        }

        // For regular indented lines, maintain the same indent
        if (prevLine.startsWith(INSTRUCTION_INDENT) || prevLine.startsWith("\t")) {
            return INSTRUCTION_INDENT;
        }

        // Count leading spaces
        int spaces = 0;
        for (char c : prevLine.toCharArray()) {
            if (c == ' ') spaces++;
            else if (c == '\t') spaces += 8;
            else break;
        }

        if (spaces >= 8) {
            return INSTRUCTION_INDENT;
        }

        // Default: instruction indent
        return INSTRUCTION_INDENT;
    }

    @Override
    public boolean isSuitableFor(@Nullable Language language) {
        return language == Z80Language.INSTANCE;
    }
}
