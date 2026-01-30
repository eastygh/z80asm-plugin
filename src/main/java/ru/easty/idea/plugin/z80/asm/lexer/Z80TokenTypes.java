package ru.easty.idea.plugin.z80.asm.lexer;

import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IElementType;

public interface Z80TokenTypes {
    // Bad character
    IElementType BAD_CHARACTER = TokenType.BAD_CHARACTER;
    IElementType WHITE_SPACE = TokenType.WHITE_SPACE;

    // Comments
    IElementType COMMENT = new Z80TokenType("COMMENT");

    // Instructions - Data Transfer
    IElementType INSTRUCTION_LD = new Z80TokenType("INSTRUCTION_LD");
    IElementType INSTRUCTION_PUSH = new Z80TokenType("INSTRUCTION_PUSH");
    IElementType INSTRUCTION_POP = new Z80TokenType("INSTRUCTION_POP");
    IElementType INSTRUCTION_EX = new Z80TokenType("INSTRUCTION_EX");
    IElementType INSTRUCTION_EXX = new Z80TokenType("INSTRUCTION_EXX");
    IElementType INSTRUCTION_LDI = new Z80TokenType("INSTRUCTION_LDI");
    IElementType INSTRUCTION_LDIR = new Z80TokenType("INSTRUCTION_LDIR");
    IElementType INSTRUCTION_LDD = new Z80TokenType("INSTRUCTION_LDD");
    IElementType INSTRUCTION_LDDR = new Z80TokenType("INSTRUCTION_LDDR");

    // Instructions - Arithmetic
    IElementType INSTRUCTION_ADD = new Z80TokenType("INSTRUCTION_ADD");
    IElementType INSTRUCTION_ADC = new Z80TokenType("INSTRUCTION_ADC");
    IElementType INSTRUCTION_SUB = new Z80TokenType("INSTRUCTION_SUB");
    IElementType INSTRUCTION_SBC = new Z80TokenType("INSTRUCTION_SBC");
    IElementType INSTRUCTION_AND = new Z80TokenType("INSTRUCTION_AND");
    IElementType INSTRUCTION_OR = new Z80TokenType("INSTRUCTION_OR");
    IElementType INSTRUCTION_XOR = new Z80TokenType("INSTRUCTION_XOR");
    IElementType INSTRUCTION_CP = new Z80TokenType("INSTRUCTION_CP");
    IElementType INSTRUCTION_INC = new Z80TokenType("INSTRUCTION_INC");
    IElementType INSTRUCTION_DEC = new Z80TokenType("INSTRUCTION_DEC");
    IElementType INSTRUCTION_DAA = new Z80TokenType("INSTRUCTION_DAA");
    IElementType INSTRUCTION_CPL = new Z80TokenType("INSTRUCTION_CPL");
    IElementType INSTRUCTION_NEG = new Z80TokenType("INSTRUCTION_NEG");
    IElementType INSTRUCTION_CCF = new Z80TokenType("INSTRUCTION_CCF");
    IElementType INSTRUCTION_SCF = new Z80TokenType("INSTRUCTION_SCF");

    // Instructions - Rotate and Shift
    IElementType INSTRUCTION_RLCA = new Z80TokenType("INSTRUCTION_RLCA");
    IElementType INSTRUCTION_RLA = new Z80TokenType("INSTRUCTION_RLA");
    IElementType INSTRUCTION_RRCA = new Z80TokenType("INSTRUCTION_RRCA");
    IElementType INSTRUCTION_RRA = new Z80TokenType("INSTRUCTION_RRA");
    IElementType INSTRUCTION_RLC = new Z80TokenType("INSTRUCTION_RLC");
    IElementType INSTRUCTION_RL = new Z80TokenType("INSTRUCTION_RL");
    IElementType INSTRUCTION_RRC = new Z80TokenType("INSTRUCTION_RRC");
    IElementType INSTRUCTION_RR = new Z80TokenType("INSTRUCTION_RR");
    IElementType INSTRUCTION_SLA = new Z80TokenType("INSTRUCTION_SLA");
    IElementType INSTRUCTION_SRA = new Z80TokenType("INSTRUCTION_SRA");
    IElementType INSTRUCTION_SRL = new Z80TokenType("INSTRUCTION_SRL");
    IElementType INSTRUCTION_RLD = new Z80TokenType("INSTRUCTION_RLD");
    IElementType INSTRUCTION_RRD = new Z80TokenType("INSTRUCTION_RRD");

    // Instructions - Bit manipulation
    IElementType INSTRUCTION_BIT = new Z80TokenType("INSTRUCTION_BIT");
    IElementType INSTRUCTION_SET = new Z80TokenType("INSTRUCTION_SET");
    IElementType INSTRUCTION_RES = new Z80TokenType("INSTRUCTION_RES");

    // Instructions - Jump
    IElementType INSTRUCTION_JP = new Z80TokenType("INSTRUCTION_JP");
    IElementType INSTRUCTION_JR = new Z80TokenType("INSTRUCTION_JR");
    IElementType INSTRUCTION_DJNZ = new Z80TokenType("INSTRUCTION_DJNZ");

    // Instructions - Call and Return
    IElementType INSTRUCTION_CALL = new Z80TokenType("INSTRUCTION_CALL");
    IElementType INSTRUCTION_RET = new Z80TokenType("INSTRUCTION_RET");
    IElementType INSTRUCTION_RETI = new Z80TokenType("INSTRUCTION_RETI");
    IElementType INSTRUCTION_RETN = new Z80TokenType("INSTRUCTION_RETN");
    IElementType INSTRUCTION_RST = new Z80TokenType("INSTRUCTION_RST");

    // Instructions - Input/Output
    IElementType INSTRUCTION_IN = new Z80TokenType("INSTRUCTION_IN");
    IElementType INSTRUCTION_OUT = new Z80TokenType("INSTRUCTION_OUT");
    IElementType INSTRUCTION_INI = new Z80TokenType("INSTRUCTION_INI");
    IElementType INSTRUCTION_INIR = new Z80TokenType("INSTRUCTION_INIR");
    IElementType INSTRUCTION_IND = new Z80TokenType("INSTRUCTION_IND");
    IElementType INSTRUCTION_INDR = new Z80TokenType("INSTRUCTION_INDR");
    IElementType INSTRUCTION_OUTI = new Z80TokenType("INSTRUCTION_OUTI");
    IElementType INSTRUCTION_OTIR = new Z80TokenType("INSTRUCTION_OTIR");
    IElementType INSTRUCTION_OUTD = new Z80TokenType("INSTRUCTION_OUTD");
    IElementType INSTRUCTION_OTDR = new Z80TokenType("INSTRUCTION_OTDR");

    // Instructions - CPU Control
    IElementType INSTRUCTION_NOP = new Z80TokenType("INSTRUCTION_NOP");
    IElementType INSTRUCTION_HALT = new Z80TokenType("INSTRUCTION_HALT");
    IElementType INSTRUCTION_DI = new Z80TokenType("INSTRUCTION_DI");
    IElementType INSTRUCTION_EI = new Z80TokenType("INSTRUCTION_EI");
    IElementType INSTRUCTION_IM = new Z80TokenType("INSTRUCTION_IM");

    // Block operations
    IElementType INSTRUCTION_CPI = new Z80TokenType("INSTRUCTION_CPI");
    IElementType INSTRUCTION_CPIR = new Z80TokenType("INSTRUCTION_CPIR");
    IElementType INSTRUCTION_CPD = new Z80TokenType("INSTRUCTION_CPD");
    IElementType INSTRUCTION_CPDR = new Z80TokenType("INSTRUCTION_CPDR");

    // Registers
    IElementType REGISTER = new Z80TokenType("REGISTER");

    // Conditions
    IElementType CONDITION = new Z80TokenType("CONDITION");

    // Labels
    IElementType LABEL = new Z80TokenType("LABEL");
    IElementType LABEL_REF = new Z80TokenType("LABEL_REF");

    // Numbers
    IElementType NUMBER = new Z80TokenType("NUMBER");

    // Strings
    IElementType STRING = new Z80TokenType("STRING");

    // Directives
    IElementType DIRECTIVE = new Z80TokenType("DIRECTIVE");

    // Operators and separators
    IElementType COMMA = new Z80TokenType("COMMA");
    IElementType COLON = new Z80TokenType("COLON");
    IElementType LPAREN = new Z80TokenType("LPAREN");
    IElementType RPAREN = new Z80TokenType("RPAREN");
    IElementType PLUS = new Z80TokenType("PLUS");
    IElementType MINUS = new Z80TokenType("MINUS");
    IElementType MULTIPLY = new Z80TokenType("MULTIPLY");
    IElementType DIVIDE = new Z80TokenType("DIVIDE");

    // Identifier (for labels and other identifiers)
    IElementType IDENTIFIER = new Z80TokenType("IDENTIFIER");

    // End of line
    IElementType EOL = new Z80TokenType("EOL");
}
