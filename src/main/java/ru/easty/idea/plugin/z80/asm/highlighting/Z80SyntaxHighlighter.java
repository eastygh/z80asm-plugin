package ru.easty.idea.plugin.z80.asm.highlighting;

import com.intellij.lexer.Lexer;
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.intellij.openapi.editor.HighlighterColors;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
import ru.easty.idea.plugin.z80.asm.lexer.Z80Lexer;
import ru.easty.idea.plugin.z80.asm.lexer.Z80TokenTypes;

import static com.intellij.openapi.editor.colors.TextAttributesKey.createTextAttributesKey;

public class Z80SyntaxHighlighter extends SyntaxHighlighterBase {

    public static final TextAttributesKey INSTRUCTION =
            createTextAttributesKey("Z80_INSTRUCTION", DefaultLanguageHighlighterColors.KEYWORD);
    public static final TextAttributesKey REGISTER =
            createTextAttributesKey("Z80_REGISTER", DefaultLanguageHighlighterColors.CONSTANT);
    public static final TextAttributesKey CONDITION =
            createTextAttributesKey("Z80_CONDITION", DefaultLanguageHighlighterColors.PREDEFINED_SYMBOL);
    public static final TextAttributesKey NUMBER =
            createTextAttributesKey("Z80_NUMBER", DefaultLanguageHighlighterColors.NUMBER);
    public static final TextAttributesKey STRING =
            createTextAttributesKey("Z80_STRING", DefaultLanguageHighlighterColors.STRING);
    public static final TextAttributesKey COMMENT =
            createTextAttributesKey("Z80_COMMENT", DefaultLanguageHighlighterColors.LINE_COMMENT);
    public static final TextAttributesKey LABEL =
            createTextAttributesKey("Z80_LABEL", DefaultLanguageHighlighterColors.FUNCTION_DECLARATION);
    public static final TextAttributesKey DIRECTIVE =
            createTextAttributesKey("Z80_DIRECTIVE", DefaultLanguageHighlighterColors.METADATA);
    public static final TextAttributesKey OPERATOR =
            createTextAttributesKey("Z80_OPERATOR", DefaultLanguageHighlighterColors.OPERATION_SIGN);
    public static final TextAttributesKey PARENTHESES =
            createTextAttributesKey("Z80_PARENTHESES", DefaultLanguageHighlighterColors.PARENTHESES);
    public static final TextAttributesKey IDENTIFIER =
            createTextAttributesKey("Z80_IDENTIFIER", DefaultLanguageHighlighterColors.IDENTIFIER);
    public static final TextAttributesKey BAD_CHARACTER =
            createTextAttributesKey("Z80_BAD_CHARACTER", HighlighterColors.BAD_CHARACTER);

    private static final TextAttributesKey[] INSTRUCTION_KEYS = new TextAttributesKey[]{INSTRUCTION};
    private static final TextAttributesKey[] REGISTER_KEYS = new TextAttributesKey[]{REGISTER};
    private static final TextAttributesKey[] CONDITION_KEYS = new TextAttributesKey[]{CONDITION};
    private static final TextAttributesKey[] NUMBER_KEYS = new TextAttributesKey[]{NUMBER};
    private static final TextAttributesKey[] STRING_KEYS = new TextAttributesKey[]{STRING};
    private static final TextAttributesKey[] COMMENT_KEYS = new TextAttributesKey[]{COMMENT};
    private static final TextAttributesKey[] LABEL_KEYS = new TextAttributesKey[]{LABEL};
    private static final TextAttributesKey[] DIRECTIVE_KEYS = new TextAttributesKey[]{DIRECTIVE};
    private static final TextAttributesKey[] OPERATOR_KEYS = new TextAttributesKey[]{OPERATOR};
    private static final TextAttributesKey[] PARENTHESES_KEYS = new TextAttributesKey[]{PARENTHESES};
    private static final TextAttributesKey[] IDENTIFIER_KEYS = new TextAttributesKey[]{IDENTIFIER};
    private static final TextAttributesKey[] BAD_CHARACTER_KEYS = new TextAttributesKey[]{BAD_CHARACTER};
    private static final TextAttributesKey[] EMPTY_KEYS = new TextAttributesKey[0];

    @Override
    public @NotNull Lexer getHighlightingLexer() {
        return new Z80Lexer();
    }

    @Override
    public TextAttributesKey @NotNull [] getTokenHighlights(IElementType tokenType) {
        if (isInstruction(tokenType)) {
            return INSTRUCTION_KEYS;
        }
        if (tokenType == Z80TokenTypes.REGISTER) {
            return REGISTER_KEYS;
        }
        if (tokenType == Z80TokenTypes.CONDITION) {
            return CONDITION_KEYS;
        }
        if (tokenType == Z80TokenTypes.NUMBER) {
            return NUMBER_KEYS;
        }
        if (tokenType == Z80TokenTypes.STRING) {
            return STRING_KEYS;
        }
        if (tokenType == Z80TokenTypes.COMMENT) {
            return COMMENT_KEYS;
        }
        if (tokenType == Z80TokenTypes.LABEL) {
            return LABEL_KEYS;
        }
        if (tokenType == Z80TokenTypes.DIRECTIVE) {
            return DIRECTIVE_KEYS;
        }
        if (tokenType == Z80TokenTypes.COMMA || tokenType == Z80TokenTypes.COLON ||
                tokenType == Z80TokenTypes.PLUS || tokenType == Z80TokenTypes.MINUS ||
                tokenType == Z80TokenTypes.MULTIPLY || tokenType == Z80TokenTypes.DIVIDE) {
            return OPERATOR_KEYS;
        }
        if (tokenType == Z80TokenTypes.LPAREN || tokenType == Z80TokenTypes.RPAREN) {
            return PARENTHESES_KEYS;
        }
        if (tokenType == Z80TokenTypes.IDENTIFIER) {
            return IDENTIFIER_KEYS;
        }
        if (tokenType == Z80TokenTypes.BAD_CHARACTER) {
            return BAD_CHARACTER_KEYS;
        }
        return EMPTY_KEYS;
    }

    private boolean isInstruction(IElementType tokenType) {
        return tokenType == Z80TokenTypes.INSTRUCTION_LD ||
                tokenType == Z80TokenTypes.INSTRUCTION_PUSH ||
                tokenType == Z80TokenTypes.INSTRUCTION_POP ||
                tokenType == Z80TokenTypes.INSTRUCTION_EX ||
                tokenType == Z80TokenTypes.INSTRUCTION_EXX ||
                tokenType == Z80TokenTypes.INSTRUCTION_LDI ||
                tokenType == Z80TokenTypes.INSTRUCTION_LDIR ||
                tokenType == Z80TokenTypes.INSTRUCTION_LDD ||
                tokenType == Z80TokenTypes.INSTRUCTION_LDDR ||
                tokenType == Z80TokenTypes.INSTRUCTION_ADD ||
                tokenType == Z80TokenTypes.INSTRUCTION_ADC ||
                tokenType == Z80TokenTypes.INSTRUCTION_SUB ||
                tokenType == Z80TokenTypes.INSTRUCTION_SBC ||
                tokenType == Z80TokenTypes.INSTRUCTION_AND ||
                tokenType == Z80TokenTypes.INSTRUCTION_OR ||
                tokenType == Z80TokenTypes.INSTRUCTION_XOR ||
                tokenType == Z80TokenTypes.INSTRUCTION_CP ||
                tokenType == Z80TokenTypes.INSTRUCTION_INC ||
                tokenType == Z80TokenTypes.INSTRUCTION_DEC ||
                tokenType == Z80TokenTypes.INSTRUCTION_DAA ||
                tokenType == Z80TokenTypes.INSTRUCTION_CPL ||
                tokenType == Z80TokenTypes.INSTRUCTION_NEG ||
                tokenType == Z80TokenTypes.INSTRUCTION_CCF ||
                tokenType == Z80TokenTypes.INSTRUCTION_SCF ||
                tokenType == Z80TokenTypes.INSTRUCTION_RLCA ||
                tokenType == Z80TokenTypes.INSTRUCTION_RLA ||
                tokenType == Z80TokenTypes.INSTRUCTION_RRCA ||
                tokenType == Z80TokenTypes.INSTRUCTION_RRA ||
                tokenType == Z80TokenTypes.INSTRUCTION_RLC ||
                tokenType == Z80TokenTypes.INSTRUCTION_RL ||
                tokenType == Z80TokenTypes.INSTRUCTION_RRC ||
                tokenType == Z80TokenTypes.INSTRUCTION_RR ||
                tokenType == Z80TokenTypes.INSTRUCTION_SLA ||
                tokenType == Z80TokenTypes.INSTRUCTION_SRA ||
                tokenType == Z80TokenTypes.INSTRUCTION_SRL ||
                tokenType == Z80TokenTypes.INSTRUCTION_RLD ||
                tokenType == Z80TokenTypes.INSTRUCTION_RRD ||
                tokenType == Z80TokenTypes.INSTRUCTION_BIT ||
                tokenType == Z80TokenTypes.INSTRUCTION_SET ||
                tokenType == Z80TokenTypes.INSTRUCTION_RES ||
                tokenType == Z80TokenTypes.INSTRUCTION_JP ||
                tokenType == Z80TokenTypes.INSTRUCTION_JR ||
                tokenType == Z80TokenTypes.INSTRUCTION_DJNZ ||
                tokenType == Z80TokenTypes.INSTRUCTION_CALL ||
                tokenType == Z80TokenTypes.INSTRUCTION_RET ||
                tokenType == Z80TokenTypes.INSTRUCTION_RETI ||
                tokenType == Z80TokenTypes.INSTRUCTION_RETN ||
                tokenType == Z80TokenTypes.INSTRUCTION_RST ||
                tokenType == Z80TokenTypes.INSTRUCTION_IN ||
                tokenType == Z80TokenTypes.INSTRUCTION_OUT ||
                tokenType == Z80TokenTypes.INSTRUCTION_INI ||
                tokenType == Z80TokenTypes.INSTRUCTION_INIR ||
                tokenType == Z80TokenTypes.INSTRUCTION_IND ||
                tokenType == Z80TokenTypes.INSTRUCTION_INDR ||
                tokenType == Z80TokenTypes.INSTRUCTION_OUTI ||
                tokenType == Z80TokenTypes.INSTRUCTION_OTIR ||
                tokenType == Z80TokenTypes.INSTRUCTION_OUTD ||
                tokenType == Z80TokenTypes.INSTRUCTION_OTDR ||
                tokenType == Z80TokenTypes.INSTRUCTION_NOP ||
                tokenType == Z80TokenTypes.INSTRUCTION_HALT ||
                tokenType == Z80TokenTypes.INSTRUCTION_DI ||
                tokenType == Z80TokenTypes.INSTRUCTION_EI ||
                tokenType == Z80TokenTypes.INSTRUCTION_IM ||
                tokenType == Z80TokenTypes.INSTRUCTION_CPI ||
                tokenType == Z80TokenTypes.INSTRUCTION_CPIR ||
                tokenType == Z80TokenTypes.INSTRUCTION_CPD ||
                tokenType == Z80TokenTypes.INSTRUCTION_CPDR;
    }
}
