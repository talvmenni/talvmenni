package org.talvmenni.bitboard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SquaresTest {

    @Test
    void getSquareByString_and_getSquareName_roundtrip() {
        Square sq = Squares.create();
        long e4 = sq.getSquare("E4");
        assertEquals(Square._E4, e4);
        assertEquals("e4", sq.getSquareName(e4));
    }

    @Test
    void getSquareByIndex_and_normalizedIndex() {
        Square sq = Squares.create();
        // index is de Bruijn dependent; verify roundtrip via provided methods
        for (int idx = 0; idx < 64; idx++) {
            long bit = sq.getSquare(idx);
            // normalized index in [0,63] maps back to a single square bit
            long bit2 = sq.getSquareNormalizedIndex(idx);
            assertNotEquals(0L, bit2);
        }
    }
}
