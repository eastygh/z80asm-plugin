package ru.easty.idea.plugin.z80.asm.formatting;

import com.intellij.application.options.IndentOptionsEditor;
import com.intellij.lang.Language;
import com.intellij.psi.codeStyle.CommonCodeStyleSettings;
import com.intellij.psi.codeStyle.LanguageCodeStyleSettingsProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.easty.idea.plugin.z80.asm.language.Z80Language;

public class Z80LanguageCodeStyleSettingsProvider extends LanguageCodeStyleSettingsProvider {

    @Override
    public @NotNull Language getLanguage() {
        return Z80Language.INSTANCE;
    }

    @Override
    public @Nullable String getCodeSample(@NotNull SettingsType settingsType) {
        return """
                ;***********************************************
                ;** Z80 Assembly Example - Classic Formatting **
                ;***********************************************

                ORG     $8000

                ; Main entry point
                ;; START
                L0000:  DI                      ; Disable Interrupts.
                        XOR     A               ; Signal coming from START.
                        LD      DE,$FFFF        ; Set pointer to top of RAM.
                        JP      L11CB           ; Jump to START-NEW.

                ;; MAIN-LOOP
                L0008:  LD      HL,($5C5D)      ; Fetch address from CH_ADD.
                        LD      ($5C5F),HL      ; Copy to error pointer.
                        JR      L0053           ; Forward to ERROR-2.

                ;; PRINT-A
                L0010:  JP      L15F2           ; Jump to PRINT-A-2.

                        DEFB    $FF, $FF, $FF   ; Unused locations.

                ;; SUBROUTINE
                L0038:  PUSH    AF              ; Save registers.
                        PUSH    HL              ;
                        LD      HL,($5C78)      ; Fetch FRAMES1.
                        INC     HL              ; Increment counter.
                        LD      ($5C78),HL      ; Store back.
                        POP     HL              ;
                        POP     AF              ;
                        EI                      ; Enable Interrupts.
                        RET                     ; Return.
                """;
    }

    @Override
    public @Nullable IndentOptionsEditor getIndentOptionsEditor() {
        return new IndentOptionsEditor();
    }

    @Override
    public void customizeDefaults(@NotNull CommonCodeStyleSettings commonSettings,
                                   @NotNull CommonCodeStyleSettings.IndentOptions indentOptions) {
        // Classic Z80 assembly uses 8 spaces for instruction indent
        indentOptions.INDENT_SIZE = 8;
        indentOptions.TAB_SIZE = 8;
        indentOptions.USE_TAB_CHARACTER = false;
        indentOptions.CONTINUATION_INDENT_SIZE = 8;
    }
}
