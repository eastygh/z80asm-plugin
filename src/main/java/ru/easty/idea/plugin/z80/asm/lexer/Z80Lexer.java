package ru.easty.idea.plugin.z80.asm.lexer;

import com.intellij.lexer.LexerBase;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Z80Lexer extends LexerBase {
    private CharSequence buffer;
    private int bufferEnd;
    private int tokenStart;
    private int tokenEnd;
    private IElementType tokenType;

    private static final Map<String, IElementType> INSTRUCTIONS = new HashMap<>();
    private static final Set<String> REGISTERS = Set.of(
            "A", "B", "C", "D", "E", "H", "L",
            "AF", "BC", "DE", "HL", "SP", "IX", "IY",
            "I", "R", "IXH", "IXL", "IYH", "IYL",
            "AF'"
    );
    private static final Set<String> CONDITIONS = Set.of(
            "NZ", "Z", "NC", "C", "PO", "PE", "P", "M"
    );
    private static final Set<String> DIRECTIVES = Set.of(
            "ORG", "EQU", "DEFL", "DB", "DW", "DS", "DEFS", "DEFB", "DEFW", "DEFM",
            "END", "IF", "ELSE", "ENDIF", "IFDEF", "IFNDEF", "INCLUDE", "INCBIN",
            "MACRO", "ENDM", "REPT", "ENDR", "SECTION", "GLOBAL", "EXTERN", "PUBLIC"
    );
    private static final Set<String> PREPROCESSOR_DIRECTIVES = Set.of(
            "DEFINE", "UNDEF", "INCLUDE", "IFDEF", "IFNDEF", "IF", "ELSE", "ELIF", "ENDIF"
    );

    static {
        // Data Transfer
        INSTRUCTIONS.put("LD", Z80TokenTypes.INSTRUCTION_LD);
        INSTRUCTIONS.put("PUSH", Z80TokenTypes.INSTRUCTION_PUSH);
        INSTRUCTIONS.put("POP", Z80TokenTypes.INSTRUCTION_POP);
        INSTRUCTIONS.put("EX", Z80TokenTypes.INSTRUCTION_EX);
        INSTRUCTIONS.put("EXX", Z80TokenTypes.INSTRUCTION_EXX);
        INSTRUCTIONS.put("LDI", Z80TokenTypes.INSTRUCTION_LDI);
        INSTRUCTIONS.put("LDIR", Z80TokenTypes.INSTRUCTION_LDIR);
        INSTRUCTIONS.put("LDD", Z80TokenTypes.INSTRUCTION_LDD);
        INSTRUCTIONS.put("LDDR", Z80TokenTypes.INSTRUCTION_LDDR);

        // Arithmetic
        INSTRUCTIONS.put("ADD", Z80TokenTypes.INSTRUCTION_ADD);
        INSTRUCTIONS.put("ADC", Z80TokenTypes.INSTRUCTION_ADC);
        INSTRUCTIONS.put("SUB", Z80TokenTypes.INSTRUCTION_SUB);
        INSTRUCTIONS.put("SBC", Z80TokenTypes.INSTRUCTION_SBC);
        INSTRUCTIONS.put("AND", Z80TokenTypes.INSTRUCTION_AND);
        INSTRUCTIONS.put("OR", Z80TokenTypes.INSTRUCTION_OR);
        INSTRUCTIONS.put("XOR", Z80TokenTypes.INSTRUCTION_XOR);
        INSTRUCTIONS.put("CP", Z80TokenTypes.INSTRUCTION_CP);
        INSTRUCTIONS.put("INC", Z80TokenTypes.INSTRUCTION_INC);
        INSTRUCTIONS.put("DEC", Z80TokenTypes.INSTRUCTION_DEC);
        INSTRUCTIONS.put("DAA", Z80TokenTypes.INSTRUCTION_DAA);
        INSTRUCTIONS.put("CPL", Z80TokenTypes.INSTRUCTION_CPL);
        INSTRUCTIONS.put("NEG", Z80TokenTypes.INSTRUCTION_NEG);
        INSTRUCTIONS.put("CCF", Z80TokenTypes.INSTRUCTION_CCF);
        INSTRUCTIONS.put("SCF", Z80TokenTypes.INSTRUCTION_SCF);

        // Rotate and Shift
        INSTRUCTIONS.put("RLCA", Z80TokenTypes.INSTRUCTION_RLCA);
        INSTRUCTIONS.put("RLA", Z80TokenTypes.INSTRUCTION_RLA);
        INSTRUCTIONS.put("RRCA", Z80TokenTypes.INSTRUCTION_RRCA);
        INSTRUCTIONS.put("RRA", Z80TokenTypes.INSTRUCTION_RRA);
        INSTRUCTIONS.put("RLC", Z80TokenTypes.INSTRUCTION_RLC);
        INSTRUCTIONS.put("RL", Z80TokenTypes.INSTRUCTION_RL);
        INSTRUCTIONS.put("RRC", Z80TokenTypes.INSTRUCTION_RRC);
        INSTRUCTIONS.put("RR", Z80TokenTypes.INSTRUCTION_RR);
        INSTRUCTIONS.put("SLA", Z80TokenTypes.INSTRUCTION_SLA);
        INSTRUCTIONS.put("SRA", Z80TokenTypes.INSTRUCTION_SRA);
        INSTRUCTIONS.put("SRL", Z80TokenTypes.INSTRUCTION_SRL);
        INSTRUCTIONS.put("RLD", Z80TokenTypes.INSTRUCTION_RLD);
        INSTRUCTIONS.put("RRD", Z80TokenTypes.INSTRUCTION_RRD);

        // Bit manipulation
        INSTRUCTIONS.put("BIT", Z80TokenTypes.INSTRUCTION_BIT);
        INSTRUCTIONS.put("SET", Z80TokenTypes.INSTRUCTION_SET);
        INSTRUCTIONS.put("RES", Z80TokenTypes.INSTRUCTION_RES);

        // Jump
        INSTRUCTIONS.put("JP", Z80TokenTypes.INSTRUCTION_JP);
        INSTRUCTIONS.put("JR", Z80TokenTypes.INSTRUCTION_JR);
        INSTRUCTIONS.put("DJNZ", Z80TokenTypes.INSTRUCTION_DJNZ);

        // Call and Return
        INSTRUCTIONS.put("CALL", Z80TokenTypes.INSTRUCTION_CALL);
        INSTRUCTIONS.put("RET", Z80TokenTypes.INSTRUCTION_RET);
        INSTRUCTIONS.put("RETI", Z80TokenTypes.INSTRUCTION_RETI);
        INSTRUCTIONS.put("RETN", Z80TokenTypes.INSTRUCTION_RETN);
        INSTRUCTIONS.put("RST", Z80TokenTypes.INSTRUCTION_RST);

        // Input/Output
        INSTRUCTIONS.put("IN", Z80TokenTypes.INSTRUCTION_IN);
        INSTRUCTIONS.put("OUT", Z80TokenTypes.INSTRUCTION_OUT);
        INSTRUCTIONS.put("INI", Z80TokenTypes.INSTRUCTION_INI);
        INSTRUCTIONS.put("INIR", Z80TokenTypes.INSTRUCTION_INIR);
        INSTRUCTIONS.put("IND", Z80TokenTypes.INSTRUCTION_IND);
        INSTRUCTIONS.put("INDR", Z80TokenTypes.INSTRUCTION_INDR);
        INSTRUCTIONS.put("OUTI", Z80TokenTypes.INSTRUCTION_OUTI);
        INSTRUCTIONS.put("OTIR", Z80TokenTypes.INSTRUCTION_OTIR);
        INSTRUCTIONS.put("OUTD", Z80TokenTypes.INSTRUCTION_OUTD);
        INSTRUCTIONS.put("OTDR", Z80TokenTypes.INSTRUCTION_OTDR);

        // CPU Control
        INSTRUCTIONS.put("NOP", Z80TokenTypes.INSTRUCTION_NOP);
        INSTRUCTIONS.put("HALT", Z80TokenTypes.INSTRUCTION_HALT);
        INSTRUCTIONS.put("DI", Z80TokenTypes.INSTRUCTION_DI);
        INSTRUCTIONS.put("EI", Z80TokenTypes.INSTRUCTION_EI);
        INSTRUCTIONS.put("IM", Z80TokenTypes.INSTRUCTION_IM);

        // Block operations
        INSTRUCTIONS.put("CPI", Z80TokenTypes.INSTRUCTION_CPI);
        INSTRUCTIONS.put("CPIR", Z80TokenTypes.INSTRUCTION_CPIR);
        INSTRUCTIONS.put("CPD", Z80TokenTypes.INSTRUCTION_CPD);
        INSTRUCTIONS.put("CPDR", Z80TokenTypes.INSTRUCTION_CPDR);
    }

    @Override
    public void start(@NotNull CharSequence buffer, int startOffset, int endOffset, int initialState) {
        this.buffer = buffer;
        this.bufferEnd = endOffset;
        this.tokenStart = startOffset;
        this.tokenEnd = startOffset;
        this.tokenType = null;
        advance();
    }

    @Override
    public int getState() {
        return 0;
    }

    @Override
    public @Nullable IElementType getTokenType() {
        return tokenType;
    }

    @Override
    public int getTokenStart() {
        return tokenStart;
    }

    @Override
    public int getTokenEnd() {
        return tokenEnd;
    }

    @Override
    public void advance() {
        tokenStart = tokenEnd;
        if (tokenStart >= bufferEnd) {
            tokenType = null;
            return;
        }

        char c = buffer.charAt(tokenStart);

        // Whitespace (excluding newlines)
        if (c == ' ' || c == '\t') {
            tokenEnd = tokenStart + 1;
            while (tokenEnd < bufferEnd) {
                char next = buffer.charAt(tokenEnd);
                if (next != ' ' && next != '\t') break;
                tokenEnd++;
            }
            tokenType = Z80TokenTypes.WHITE_SPACE;
            return;
        }

        // End of line
        if (c == '\n' || c == '\r') {
            tokenEnd = tokenStart + 1;
            if (c == '\r' && tokenEnd < bufferEnd && buffer.charAt(tokenEnd) == '\n') {
                tokenEnd++;
            }
            tokenType = Z80TokenTypes.EOL;
            return;
        }

        // Comments (semicolon style)
        if (c == ';') {
            tokenEnd = tokenStart + 1;
            while (tokenEnd < bufferEnd && buffer.charAt(tokenEnd) != '\n' && buffer.charAt(tokenEnd) != '\r') {
                tokenEnd++;
            }
            tokenType = Z80TokenTypes.COMMENT;
            return;
        }

        // String literals
        if (c == '"' || c == '\'') {
            char quote = c;
            tokenEnd = tokenStart + 1;
            while (tokenEnd < bufferEnd) {
                char ch = buffer.charAt(tokenEnd);
                if (ch == quote) {
                    tokenEnd++;
                    break;
                }
                if (ch == '\n' || ch == '\r') break;
                tokenEnd++;
            }
            tokenType = Z80TokenTypes.STRING;
            return;
        }

        // Preprocessor directives (#define, #include, etc.)
        if (c == '#') {
            tokenEnd = tokenStart + 1;
            // Check if followed by letters (preprocessor directive) or hex digits (number)
            if (tokenEnd < bufferEnd && Character.isLetter(buffer.charAt(tokenEnd))) {
                // Could be preprocessor directive - read the whole word
                while (tokenEnd < bufferEnd && Character.isLetterOrDigit(buffer.charAt(tokenEnd))) {
                    tokenEnd++;
                }
                String word = buffer.subSequence(tokenStart + 1, tokenEnd).toString().toUpperCase();
                if (PREPROCESSOR_DIRECTIVES.contains(word)) {
                    tokenType = Z80TokenTypes.DIRECTIVE;
                    return;
                }
                // Not a known preprocessor directive - treat # as bad character
                // Reset and let it be parsed as individual tokens
                tokenEnd = tokenStart + 1;
                tokenType = Z80TokenTypes.BAD_CHARACTER;
                return;
            }
            // Hex number: #FF
            while (tokenEnd < bufferEnd && isHexDigit(buffer.charAt(tokenEnd))) {
                tokenEnd++;
            }
            if (tokenEnd > tokenStart + 1) {
                tokenType = Z80TokenTypes.NUMBER;
                return;
            }
            // Just # alone - bad character
            tokenType = Z80TokenTypes.BAD_CHARACTER;
            return;
        }

        // Numbers (decimal, hex, binary)
        if (Character.isDigit(c) || (c == '$') || (c == '%' && tokenStart + 1 < bufferEnd && isBinaryDigit(buffer.charAt(tokenStart + 1)))) {
            tokenEnd = tokenStart;
            if (c == '$') {
                // Hex number: $FF
                tokenEnd++;
                while (tokenEnd < bufferEnd && isHexDigit(buffer.charAt(tokenEnd))) {
                    tokenEnd++;
                }
            } else if (c == '%') {
                // Binary number: %10101010
                tokenEnd++;
                while (tokenEnd < bufferEnd && isBinaryDigit(buffer.charAt(tokenEnd))) {
                    tokenEnd++;
                }
            } else if (c == '0' && tokenEnd + 1 < bufferEnd && (buffer.charAt(tokenEnd + 1) == 'x' || buffer.charAt(tokenEnd + 1) == 'X')) {
                // Hex number: 0xFF
                tokenEnd += 2;
                while (tokenEnd < bufferEnd && isHexDigit(buffer.charAt(tokenEnd))) {
                    tokenEnd++;
                }
            } else {
                // Decimal number or hex with H suffix
                while (tokenEnd < bufferEnd && (isHexDigit(buffer.charAt(tokenEnd)))) {
                    tokenEnd++;
                }
                // Check for H suffix
                if (tokenEnd < bufferEnd && (buffer.charAt(tokenEnd) == 'H' || buffer.charAt(tokenEnd) == 'h')) {
                    tokenEnd++;
                }
            }
            tokenType = Z80TokenTypes.NUMBER;
            return;
        }

        // Operators and separators
        if (c == ',') {
            tokenEnd = tokenStart + 1;
            tokenType = Z80TokenTypes.COMMA;
            return;
        }
        if (c == ':') {
            tokenEnd = tokenStart + 1;
            tokenType = Z80TokenTypes.COLON;
            return;
        }
        if (c == '(') {
            tokenEnd = tokenStart + 1;
            tokenType = Z80TokenTypes.LPAREN;
            return;
        }
        if (c == ')') {
            tokenEnd = tokenStart + 1;
            tokenType = Z80TokenTypes.RPAREN;
            return;
        }
        if (c == '+') {
            tokenEnd = tokenStart + 1;
            tokenType = Z80TokenTypes.PLUS;
            return;
        }
        if (c == '-') {
            tokenEnd = tokenStart + 1;
            tokenType = Z80TokenTypes.MINUS;
            return;
        }
        if (c == '*') {
            tokenEnd = tokenStart + 1;
            tokenType = Z80TokenTypes.MULTIPLY;
            return;
        }
        if (c == '/') {
            tokenEnd = tokenStart + 1;
            tokenType = Z80TokenTypes.DIVIDE;
            return;
        }

        // Identifiers, instructions, registers, labels
        if (Character.isLetter(c) || c == '_' || c == '.' || c == '@') {
            tokenEnd = tokenStart + 1;
            while (tokenEnd < bufferEnd) {
                char ch = buffer.charAt(tokenEnd);
                if (!Character.isLetterOrDigit(ch) && ch != '_' && ch != '\'') break;
                tokenEnd++;
            }

            String word = buffer.subSequence(tokenStart, tokenEnd).toString();
            String upperWord = word.toUpperCase();

            // Check if it's a directive (starts with .)
            if (c == '.') {
                String directiveName = upperWord.substring(1);
                if (DIRECTIVES.contains(directiveName)) {
                    tokenType = Z80TokenTypes.DIRECTIVE;
                    return;
                }
            }

            // Check for directives without dot
            if (DIRECTIVES.contains(upperWord)) {
                tokenType = Z80TokenTypes.DIRECTIVE;
                return;
            }

            // Check for instructions
            IElementType instructionType = INSTRUCTIONS.get(upperWord);
            if (instructionType != null) {
                tokenType = instructionType;
                return;
            }

            // Check for registers
            if (REGISTERS.contains(upperWord)) {
                tokenType = Z80TokenTypes.REGISTER;
                return;
            }

            // Check for conditions
            if (CONDITIONS.contains(upperWord)) {
                tokenType = Z80TokenTypes.CONDITION;
                return;
            }

            // Check if followed by colon (label definition)
            int lookAhead = tokenEnd;
            while (lookAhead < bufferEnd && (buffer.charAt(lookAhead) == ' ' || buffer.charAt(lookAhead) == '\t')) {
                lookAhead++;
            }
            if (lookAhead < bufferEnd && buffer.charAt(lookAhead) == ':') {
                tokenType = Z80TokenTypes.LABEL;
                return;
            }

            // Otherwise it's an identifier (could be a label reference)
            tokenType = Z80TokenTypes.IDENTIFIER;
            return;
        }

        // Bad character
        tokenEnd = tokenStart + 1;
        tokenType = Z80TokenTypes.BAD_CHARACTER;
    }

    private boolean isHexDigit(char c) {
        return Character.isDigit(c) || (c >= 'A' && c <= 'F') || (c >= 'a' && c <= 'f');
    }

    private boolean isBinaryDigit(char c) {
        return c == '0' || c == '1';
    }

    @Override
    public @NotNull CharSequence getBufferSequence() {
        return buffer;
    }

    @Override
    public int getBufferEnd() {
        return bufferEnd;
    }
}
