package ru.easty.idea.plugin.z80.asm.highlighting;

import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighter;
import com.intellij.openapi.options.colors.AttributesDescriptor;
import com.intellij.openapi.options.colors.ColorDescriptor;
import com.intellij.openapi.options.colors.ColorSettingsPage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.easty.idea.plugin.z80.asm.file.Z80Icons;

import javax.swing.*;
import java.util.Map;

public class Z80ColorSettingsPage implements ColorSettingsPage {

    private static final AttributesDescriptor[] DESCRIPTORS = new AttributesDescriptor[]{
            new AttributesDescriptor("Instruction", Z80SyntaxHighlighter.INSTRUCTION),
            new AttributesDescriptor("Register", Z80SyntaxHighlighter.REGISTER),
            new AttributesDescriptor("Condition", Z80SyntaxHighlighter.CONDITION),
            new AttributesDescriptor("Number", Z80SyntaxHighlighter.NUMBER),
            new AttributesDescriptor("String", Z80SyntaxHighlighter.STRING),
            new AttributesDescriptor("Comment", Z80SyntaxHighlighter.COMMENT),
            new AttributesDescriptor("Label", Z80SyntaxHighlighter.LABEL),
            new AttributesDescriptor("Directive", Z80SyntaxHighlighter.DIRECTIVE),
            new AttributesDescriptor("Operator", Z80SyntaxHighlighter.OPERATOR),
            new AttributesDescriptor("Parentheses", Z80SyntaxHighlighter.PARENTHESES),
            new AttributesDescriptor("Identifier", Z80SyntaxHighlighter.IDENTIFIER),
    };

    @Override
    public @Nullable Icon getIcon() {
        return Z80Icons.FILE;
    }

    @Override
    public @NotNull SyntaxHighlighter getHighlighter() {
        return new Z80SyntaxHighlighter();
    }

    @Override
    public @NotNull String getDemoText() {
        return """
                ; Z80 Assembly Example
                ; This is a comment

                ORG $8000           ; Set origin address

                start:              ; Label definition
                    LD A, $FF       ; Load immediate value
                    LD HL, $4000    ; Load 16-bit immediate
                    LD (HL), A      ; Store to memory

                    LD B, 10        ; Loop counter
                loop:
                    DEC B           ; Decrement B
                    JR NZ, loop     ; Jump if not zero

                    CALL subroutine ; Call subroutine
                    JP start        ; Jump to start

                subroutine:
                    PUSH AF         ; Save registers
                    PUSH BC

                    IN A, ($FE)     ; Input from port
                    AND %00011111   ; Mask bits
                    OUT ($FE), A    ; Output to port

                    POP BC          ; Restore registers
                    POP AF
                    RET             ; Return

                data:
                    DB "Hello", 0   ; String data
                    DW $1234        ; Word data

                END
                """;
    }

    @Override
    public @Nullable Map<String, TextAttributesKey> getAdditionalHighlightingTagToDescriptorMap() {
        return null;
    }

    @Override
    public AttributesDescriptor @NotNull [] getAttributeDescriptors() {
        return DESCRIPTORS;
    }

    @Override
    public ColorDescriptor @NotNull [] getColorDescriptors() {
        return ColorDescriptor.EMPTY_ARRAY;
    }

    @Override
    public @NotNull String getDisplayName() {
        return "Z80 Assembly";
    }
}
