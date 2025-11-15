package org.talvmenni.bitboard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiagonalMasksTest {

    private static String toBinary64(long v) {
        String s = Long.toBinaryString(v);
        if (s.length() < 64) {
            s = "0".repeat(64 - s.length()) + s;
        }
        return s;
    }

    @Test
    void slash_A1H8_has_main_diagonal_bits() {
        long expected = Square._A1 | Square._B2 | Square._C3 | Square._D4 |
                Square._E5 | Square._F6 | Square._G7 | Square._H8;
        assertEquals(toBinary64(expected), toBinary64(SlashDiagonal._A1H8));
    }

    @Test
    void backslash_A8H1_has_anti_diagonal_bits() {
        long expected = Square._A8 | Square._B7 | Square._C6 | Square._D5 |
                Square._E4 | Square._F3 | Square._G2 | Square._H1;
        assertEquals(toBinary64(expected), toBinary64(BackSlashDiagonal._A8H1));
    }
}
