package ru.easty.idea.plugin.z80.asm.formatting;

import com.intellij.formatting.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.TokenType;
import com.intellij.psi.codeStyle.CommonCodeStyleSettings;
import com.intellij.psi.formatter.common.AbstractBlock;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.easty.idea.plugin.z80.asm.lexer.Z80TokenTypes;
import ru.easty.idea.plugin.z80.asm.psi.Z80ElementTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Z80Block extends AbstractBlock {

    // Column positions for Z80 assembly formatting (classic style)
    public static final int INSTRUCTION_COLUMN = 8;
    public static final int OPERAND_COLUMN = 16;

    // Directives that should NOT be indented (stay at column 0)
    private static final Set<String> NO_INDENT_DIRECTIVES = Set.of(
            "ORG", "END", "SECTION", "INCLUDE", "INCBIN",
            "IF", "ELSE", "ENDIF", "IFDEF", "IFNDEF",
            "MACRO", "ENDM", "EQU", "DEFL"
    );

    // Directives that should be indented (like instructions)
    private static final Set<String> INDENT_DIRECTIVES = Set.of(
            "DB", "DW", "DS", "DEFS", "DEFB", "DEFW", "DEFM"
    );

    private final SpacingBuilder spacingBuilder;
    private final CommonCodeStyleSettings.IndentOptions indentOptions;
    private final Indent indent;

    public Z80Block(@NotNull ASTNode node,
                    @Nullable Wrap wrap,
                    @Nullable Alignment alignment,
                    @NotNull SpacingBuilder spacingBuilder,
                    @Nullable CommonCodeStyleSettings.IndentOptions indentOptions) {
        super(node, wrap, alignment);
        this.spacingBuilder = spacingBuilder;
        this.indentOptions = indentOptions;
        this.indent = calculateIndent(node);
    }

    private Indent calculateIndent(ASTNode node) {
        IElementType type = node.getElementType();
        String text = node.getText().toUpperCase();

        // Comments at column 0 - no indent
        if (type == Z80TokenTypes.COMMENT) {
            return Indent.getAbsoluteNoneIndent();
        }

        // Labels start at column 0
        if (type == Z80TokenTypes.LABEL || type == Z80ElementTypes.LABEL_DEFINITION) {
            return Indent.getAbsoluteNoneIndent();
        }

        // Directives - check which type
        if (type == Z80TokenTypes.DIRECTIVE) {
            // Remove leading dot if present
            String directive = text.startsWith(".") ? text.substring(1) : text;
            if (NO_INDENT_DIRECTIVES.contains(directive)) {
                return Indent.getAbsoluteNoneIndent();
            }
            if (INDENT_DIRECTIVES.contains(directive)) {
                return Indent.getSpaceIndent(INSTRUCTION_COLUMN);
            }
            // Default for unknown directives - no indent
            return Indent.getAbsoluteNoneIndent();
        }

        // Instructions at column 8
        if (isInstruction(type)) {
            return Indent.getSpaceIndent(INSTRUCTION_COLUMN);
        }

        return Indent.getNoneIndent();
    }

    @Override
    protected List<Block> buildChildren() {
        List<Block> blocks = new ArrayList<>();
        ASTNode child = myNode.getFirstChildNode();

        while (child != null) {
            IElementType type = child.getElementType();
            if (type != TokenType.WHITE_SPACE && type != Z80TokenTypes.EOL) {
                blocks.add(new Z80Block(
                        child,
                        Wrap.createWrap(WrapType.NONE, false),
                        null,
                        spacingBuilder,
                        indentOptions
                ));
            }
            child = child.getTreeNext();
        }

        return blocks;
    }

    @Override
    public @Nullable Spacing getSpacing(@Nullable Block child1, @NotNull Block child2) {
        if (child1 == null) {
            return null;
        }

        if (child1 instanceof Z80Block && child2 instanceof Z80Block) {
            Z80Block block1 = (Z80Block) child1;
            Z80Block block2 = (Z80Block) child2;

            IElementType type1 = block1.getNode().getElementType();
            IElementType type2 = block2.getNode().getElementType();

            // After label colon - 2 spaces to instruction
            if (type1 == Z80TokenTypes.COLON) {
                if (isInstruction(type2) || type2 == Z80TokenTypes.DIRECTIVE) {
                    return Spacing.createSpacing(2, 2, 0, false, 0);
                }
            }

            // Space after comma in operands
            if (type1 == Z80TokenTypes.COMMA) {
                return Spacing.createSpacing(1, 1, 0, false, 0);
            }

            // No space before comma
            if (type2 == Z80TokenTypes.COMMA) {
                return Spacing.createSpacing(0, 0, 0, false, 0);
            }

            // No space inside parentheses
            if (type1 == Z80TokenTypes.LPAREN || type2 == Z80TokenTypes.RPAREN) {
                return Spacing.createSpacing(0, 0, 0, false, 0);
            }

            // Space between instruction/directive and operand
            if (isInstruction(type1) || type1 == Z80TokenTypes.DIRECTIVE) {
                if (type2 == Z80TokenTypes.COMMENT) {
                    return Spacing.createSpacing(2, Integer.MAX_VALUE, 0, true, 0);
                }
                if (type2 != Z80TokenTypes.EOL) {
                    // Pad to align operands
                    int instrLen = block1.getNode().getTextLength();
                    int spaces = Math.max(1, OPERAND_COLUMN - INSTRUCTION_COLUMN - instrLen);
                    return Spacing.createSpacing(spaces, spaces, 0, false, 0);
                }
            }

            // Comment after operand
            if (type2 == Z80TokenTypes.COMMENT) {
                return Spacing.createSpacing(2, Integer.MAX_VALUE, 0, true, 0);
            }
        }

        return spacingBuilder.getSpacing(this, child1, child2);
    }

    @Override
    public @NotNull Indent getIndent() {
        return indent;
    }

    @Override
    public @Nullable Indent getChildIndent() {
        return Indent.getSpaceIndent(INSTRUCTION_COLUMN);
    }

    @Override
    public boolean isLeaf() {
        return myNode.getFirstChildNode() == null;
    }

    private boolean isInstruction(IElementType type) {
        return type == Z80TokenTypes.INSTRUCTION_LD ||
                type == Z80TokenTypes.INSTRUCTION_PUSH ||
                type == Z80TokenTypes.INSTRUCTION_POP ||
                type == Z80TokenTypes.INSTRUCTION_EX ||
                type == Z80TokenTypes.INSTRUCTION_EXX ||
                type == Z80TokenTypes.INSTRUCTION_LDI ||
                type == Z80TokenTypes.INSTRUCTION_LDIR ||
                type == Z80TokenTypes.INSTRUCTION_LDD ||
                type == Z80TokenTypes.INSTRUCTION_LDDR ||
                type == Z80TokenTypes.INSTRUCTION_ADD ||
                type == Z80TokenTypes.INSTRUCTION_ADC ||
                type == Z80TokenTypes.INSTRUCTION_SUB ||
                type == Z80TokenTypes.INSTRUCTION_SBC ||
                type == Z80TokenTypes.INSTRUCTION_AND ||
                type == Z80TokenTypes.INSTRUCTION_OR ||
                type == Z80TokenTypes.INSTRUCTION_XOR ||
                type == Z80TokenTypes.INSTRUCTION_CP ||
                type == Z80TokenTypes.INSTRUCTION_INC ||
                type == Z80TokenTypes.INSTRUCTION_DEC ||
                type == Z80TokenTypes.INSTRUCTION_DAA ||
                type == Z80TokenTypes.INSTRUCTION_CPL ||
                type == Z80TokenTypes.INSTRUCTION_NEG ||
                type == Z80TokenTypes.INSTRUCTION_CCF ||
                type == Z80TokenTypes.INSTRUCTION_SCF ||
                type == Z80TokenTypes.INSTRUCTION_RLCA ||
                type == Z80TokenTypes.INSTRUCTION_RLA ||
                type == Z80TokenTypes.INSTRUCTION_RRCA ||
                type == Z80TokenTypes.INSTRUCTION_RRA ||
                type == Z80TokenTypes.INSTRUCTION_RLC ||
                type == Z80TokenTypes.INSTRUCTION_RL ||
                type == Z80TokenTypes.INSTRUCTION_RRC ||
                type == Z80TokenTypes.INSTRUCTION_RR ||
                type == Z80TokenTypes.INSTRUCTION_SLA ||
                type == Z80TokenTypes.INSTRUCTION_SRA ||
                type == Z80TokenTypes.INSTRUCTION_SRL ||
                type == Z80TokenTypes.INSTRUCTION_RLD ||
                type == Z80TokenTypes.INSTRUCTION_RRD ||
                type == Z80TokenTypes.INSTRUCTION_BIT ||
                type == Z80TokenTypes.INSTRUCTION_SET ||
                type == Z80TokenTypes.INSTRUCTION_RES ||
                type == Z80TokenTypes.INSTRUCTION_JP ||
                type == Z80TokenTypes.INSTRUCTION_JR ||
                type == Z80TokenTypes.INSTRUCTION_DJNZ ||
                type == Z80TokenTypes.INSTRUCTION_CALL ||
                type == Z80TokenTypes.INSTRUCTION_RET ||
                type == Z80TokenTypes.INSTRUCTION_RETI ||
                type == Z80TokenTypes.INSTRUCTION_RETN ||
                type == Z80TokenTypes.INSTRUCTION_RST ||
                type == Z80TokenTypes.INSTRUCTION_IN ||
                type == Z80TokenTypes.INSTRUCTION_OUT ||
                type == Z80TokenTypes.INSTRUCTION_INI ||
                type == Z80TokenTypes.INSTRUCTION_INIR ||
                type == Z80TokenTypes.INSTRUCTION_IND ||
                type == Z80TokenTypes.INSTRUCTION_INDR ||
                type == Z80TokenTypes.INSTRUCTION_OUTI ||
                type == Z80TokenTypes.INSTRUCTION_OTIR ||
                type == Z80TokenTypes.INSTRUCTION_OUTD ||
                type == Z80TokenTypes.INSTRUCTION_OTDR ||
                type == Z80TokenTypes.INSTRUCTION_NOP ||
                type == Z80TokenTypes.INSTRUCTION_HALT ||
                type == Z80TokenTypes.INSTRUCTION_DI ||
                type == Z80TokenTypes.INSTRUCTION_EI ||
                type == Z80TokenTypes.INSTRUCTION_IM ||
                type == Z80TokenTypes.INSTRUCTION_CPI ||
                type == Z80TokenTypes.INSTRUCTION_CPIR ||
                type == Z80TokenTypes.INSTRUCTION_CPD ||
                type == Z80TokenTypes.INSTRUCTION_CPDR;
    }
}
