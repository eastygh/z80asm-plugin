package ru.easty.idea.plugin.z80.asm.completion;

import com.intellij.codeInsight.completion.*;
import com.intellij.codeInsight.lookup.LookupElementBuilder;
import com.intellij.patterns.PlatformPatterns;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiFile;
import com.intellij.util.ProcessingContext;
import org.jetbrains.annotations.NotNull;
import ru.easty.idea.plugin.z80.asm.file.Z80Icons;
import ru.easty.idea.plugin.z80.asm.language.Z80Language;
import ru.easty.idea.plugin.z80.asm.psi.Z80LabelDefinition;

import java.util.HashSet;
import java.util.Set;

public class Z80CompletionContributor extends CompletionContributor {

    // All Z80 instructions
    private static final String[] INSTRUCTIONS = {
            // Data Transfer
            "LD", "PUSH", "POP", "EX", "EXX", "LDI", "LDIR", "LDD", "LDDR",
            // Arithmetic
            "ADD", "ADC", "SUB", "SBC", "AND", "OR", "XOR", "CP", "INC", "DEC",
            "DAA", "CPL", "NEG", "CCF", "SCF",
            // Rotate and Shift
            "RLCA", "RLA", "RRCA", "RRA", "RLC", "RL", "RRC", "RR",
            "SLA", "SRA", "SRL", "RLD", "RRD",
            // Bit manipulation
            "BIT", "SET", "RES",
            // Jump
            "JP", "JR", "DJNZ",
            // Call and Return
            "CALL", "RET", "RETI", "RETN", "RST",
            // Input/Output
            "IN", "OUT", "INI", "INIR", "IND", "INDR", "OUTI", "OTIR", "OUTD", "OTDR",
            // CPU Control
            "NOP", "HALT", "DI", "EI", "IM",
            // Block operations
            "CPI", "CPIR", "CPD", "CPDR"
    };

    // All Z80 registers
    private static final String[] REGISTERS = {
            "A", "B", "C", "D", "E", "H", "L",
            "AF", "BC", "DE", "HL", "SP", "IX", "IY",
            "I", "R", "IXH", "IXL", "IYH", "IYL",
            "AF'"
    };

    // Condition flags
    private static final String[] CONDITIONS = {
            "NZ", "Z", "NC", "C", "PO", "PE", "P", "M"
    };

    // Assembler directives
    private static final String[] DIRECTIVES = {
            "ORG", "EQU", "DEFL", "DB", "DW", "DS", "DEFS", "DEFB", "DEFW", "DEFM",
            "END", "IF", "ELSE", "ENDIF", "IFDEF", "IFNDEF", "INCLUDE", "INCBIN",
            "MACRO", "ENDM", "REPT", "ENDR", "SECTION", "GLOBAL", "EXTERN", "PUBLIC"
    };

    public Z80CompletionContributor() {
        extend(CompletionType.BASIC,
                PlatformPatterns.psiElement().withLanguage(Z80Language.INSTANCE),
                new CompletionProvider<>() {
                    @Override
                    protected void addCompletions(@NotNull CompletionParameters parameters,
                                                  @NotNull ProcessingContext context,
                                                  @NotNull CompletionResultSet resultSet) {

                        PsiElement position = parameters.getPosition();
                        String prefix = resultSet.getPrefixMatcher().getPrefix().toUpperCase();

                        // Add instructions
                        for (String instruction : INSTRUCTIONS) {
                            if (instruction.startsWith(prefix) || prefix.isEmpty()) {
                                resultSet.addElement(
                                        LookupElementBuilder.create(instruction)
                                                .withIcon(Z80Icons.FILE)
                                                .withTypeText("instruction")
                                                .withBoldness(true)
                                                .withInsertHandler(new InstructionInsertHandler())
                                );
                            }
                        }

                        // Add registers
                        for (String register : REGISTERS) {
                            if (register.startsWith(prefix) || prefix.isEmpty()) {
                                resultSet.addElement(
                                        LookupElementBuilder.create(register)
                                                .withIcon(Z80Icons.FILE)
                                                .withTypeText("register")
                                                .withItemTextItalic(true)
                                );
                            }
                        }

                        // Add conditions
                        for (String condition : CONDITIONS) {
                            if (condition.startsWith(prefix) || prefix.isEmpty()) {
                                resultSet.addElement(
                                        LookupElementBuilder.create(condition)
                                                .withIcon(Z80Icons.FILE)
                                                .withTypeText("condition")
                                );
                            }
                        }

                        // Add directives
                        for (String directive : DIRECTIVES) {
                            if (directive.startsWith(prefix) || prefix.isEmpty()) {
                                resultSet.addElement(
                                        LookupElementBuilder.create(directive)
                                                .withIcon(Z80Icons.FILE)
                                                .withTypeText("directive")
                                                .withItemTextForeground(java.awt.Color.GRAY)
                                );
                            }
                        }

                        // Add labels from the file
                        addLabelsFromFile(parameters.getOriginalFile(), resultSet, prefix);
                    }
                });
    }

    private void addLabelsFromFile(PsiFile file, CompletionResultSet resultSet, String prefix) {
        Set<String> addedLabels = new HashSet<>();
        collectLabels(file, addedLabels);

        for (String label : addedLabels) {
            String upperLabel = label.toUpperCase();
            if (upperLabel.startsWith(prefix)) {
                resultSet.addElement(
                        LookupElementBuilder.create(label)
                                .withIcon(Z80Icons.FILE)
                                .withTypeText("label")
                                .withItemTextUnderlined(true)
                );
            }
        }
    }

    private void collectLabels(PsiElement element, Set<String> labels) {
        if (element instanceof Z80LabelDefinition) {
            String name = ((Z80LabelDefinition) element).getLabelName();
            if (name != null && !name.isEmpty()) {
                labels.add(name);
            }
        }
        for (PsiElement child : element.getChildren()) {
            collectLabels(child, labels);
        }
    }

    // Insert handler to add space after instruction
    private static class InstructionInsertHandler implements InsertHandler<com.intellij.codeInsight.lookup.LookupElement> {
        @Override
        public void handleInsert(@NotNull InsertionContext context, @NotNull com.intellij.codeInsight.lookup.LookupElement item) {
            String instruction = item.getLookupString();
            // Don't add space for instructions without operands
            if (!instruction.equals("NOP") && !instruction.equals("HALT") &&
                    !instruction.equals("EI") && !instruction.equals("DI") &&
                    !instruction.equals("EXX") && !instruction.equals("RET") &&
                    !instruction.equals("RETI") && !instruction.equals("RETN") &&
                    !instruction.equals("DAA") && !instruction.equals("CPL") &&
                    !instruction.equals("CCF") && !instruction.equals("SCF") &&
                    !instruction.equals("RLCA") && !instruction.equals("RLA") &&
                    !instruction.equals("RRCA") && !instruction.equals("RRA") &&
                    !instruction.equals("LDIR") && !instruction.equals("LDDR") &&
                    !instruction.equals("CPIR") && !instruction.equals("CPDR") &&
                    !instruction.equals("INIR") && !instruction.equals("INDR") &&
                    !instruction.equals("OTIR") && !instruction.equals("OTDR")) {
                context.getDocument().insertString(context.getTailOffset(), " ");
                context.getEditor().getCaretModel().moveToOffset(context.getTailOffset());
            }
        }
    }
}
