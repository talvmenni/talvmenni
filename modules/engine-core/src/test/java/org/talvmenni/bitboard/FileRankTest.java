package org.talvmenni.bitboard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FileRankTest {

    @Test
    void file_masks_match_square_ors() {
        long fileA = Square._A1 | Square._A2 | Square._A3 | Square._A4 | Square._A5 | Square._A6 | Square._A7 | Square._A8;
        long fileH = Square._H1 | Square._H2 | Square._H3 | Square._H4 | Square._H5 | Square._H6 | Square._H7 | Square._H8;
        assertEquals(fileA, File._A);
        assertEquals(fileH, File._H);
    }

    @Test
    void rank_masks_match_square_ors() {
        long rank1 = Square._A1 | Square._B1 | Square._C1 | Square._D1 | Square._E1 | Square._F1 | Square._G1 | Square._H1;
        long rank8 = Square._A8 | Square._B8 | Square._C8 | Square._D8 | Square._E8 | Square._F8 | Square._G8 | Square._H8;
        assertEquals(rank1, Rank._1);
        assertEquals(rank8, Rank._8);
    }
}
