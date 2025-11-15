package org.talvmenni.bitboard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RookMaskTest {

    private static String toBinary64(long v) {
        String s = Long.toBinaryString(v);
        if (s.length() < 64) {
            s = "0".repeat(64 - s.length()) + s;
        }
        return s;
    }

    private static String row(String eightBits) {
        // eightBits is a left-to-right A..H row like 01111111
        return eightBits.repeat(8);
    }

    private static String rowsFromBottom(int bottomRowsOnes) {
        // Build 64-bit string with bottomRowsOnes rows set to 11111111, others 00000000
        String ones = "11111111";
        String zeros = "00000000";
        StringBuilder b = new StringBuilder(64);
        // ranks 8..1 correspond to top->bottom rows in the binary string
        for (int rank = 8; rank >= 1; rank--) {
            b.append(rank <= bottomRowsOnes ? ones : zeros);
        }
        return b.toString();
    }

    private static String rowsFromTop(int topRowsOnes) {
        String ones = "11111111";
        String zeros = "00000000";
        StringBuilder b = new StringBuilder(64);
        for (int i = 1; i <= 8; i++) {
            b.append(i <= topRowsOnes ? ones : zeros);
        }
        return b.toString();
    }

    @Test
    void west2east_from_file_A_is_full_board() {
        assertEquals("1".repeat(64), toBinary64(RookMask._WEST2EAST_FROM_FILE_A));
    }

    @Test
    void west2east_from_file_B_has_B_to_H_in_each_rank() {
        String expected = row("01111111");
        assertEquals(expected, toBinary64(RookMask._WEST2EAST_FROM_FILE_B));
    }

    @Test
    void west2east_from_file_H_has_only_file_H() {
        String expected = row("00000001");
        assertEquals(expected, toBinary64(RookMask._WEST2EAST_FROM_FILE_H));
    }

    @Test
    void east2west_from_file_A_has_only_file_A() {
        String expected = row("10000000");
        assertEquals(expected, toBinary64(RookMask._EAST2WEST_FROM_FILE_A));
    }

    @Test
    void east2west_from_file_H_is_full_board() {
        assertEquals("1".repeat(64), toBinary64(RookMask._EAST2WEST_FROM_FILE_H));
    }

    @Test
    void north2south_from_rank_3_has_ranks_1_to_3_set() {
        String expected = rowsFromBottom(3);
        assertEquals(expected, toBinary64(RookMask._NORTH2SOUTH_FROM_RANK_3));
    }

    @Test
    void south2north_from_rank_6_has_ranks_6_to_8_set() {
        // For SOUTH2NORTH_FROM_RANK_6, the top 3 ranks (6..8) are set
        String expected = rowsFromTop(3);
        assertEquals(expected, toBinary64(RookMask._SOUTH2NORTH_FROM_RANK_6));
    }
}
