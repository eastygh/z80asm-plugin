; Z80 Assembly Example File
; Test syntax highlighting

ORG     $8000           ; Program start address
; Constants
SCREEN_START    EQU     $4000
ATTR_START      EQU     $5800
BORDER_PORT     EQU     $FE
; Main entry point
main:
        DI                  ; Disable interrupts
        LD      SP, $FFFF        ; Set stack pointer
; Clear screen
        LD      HL, SCREEN_START
        LD      DE, SCREEN_START + 1
        LD      BC, 6143
        LD      (HL), 0
        LDIR
; Set border color
        LD      A, 2             ; Red border
        OUT     (BORDER_PORT), A
; Main loop
loop:
        CALL    update_screen
        CALL    check_input
; Check for exit
        CP      'Q'
        JR      Z, exit

        JP      loop
; Subroutines
update_screen:
        PUSH    AF
        PUSH    BC
        PUSH    HL

        LD      HL, SCREEN_START
        LD      B, 192           ; Screen lines

.line_loop:
        LD      A, B
        AND     %00000111       ; Get line pattern
        LD      (HL), A
        INC     HL
        DJNZ    .line_loop

        POP     HL
        POP     BC
        POP     AF
        RET     check_input:  IN      A, ($FE)         ; Read keyboard
        AND     %00011111       ; Mask lower 5 bits
        CP      $1F              ; No key pressed?
        RET     Z
; Convert to ASCII (simplified)
        ADD     A, 'A'
        RET     exit:  EI                  ; Enable interrupts
        RET
; Data section
message:
        DB      "Hello Z80!", 0

sprite_data:
        DB      %11111111
        DB      %10000001
        DB      %10111101
        DB      %10100101
        DB      %10100101
        DB      %10111101
        DB      %10000001
        DB      %11111111

lookup_table:
        DW      $0000, $0100, $0200, $0300
        DW      $0400, $0500, $0600, $0700

END
