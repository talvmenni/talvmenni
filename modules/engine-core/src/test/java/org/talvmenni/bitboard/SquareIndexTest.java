package org.talvmenni.bitboard;

import org.junit.jupiter.api.Test;

import java.util.BitSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SquareIndexTest {

    @Test
    void util_index_returns_64_unique_values() {
        long[] squares = {
                Square._A8, Square._B8, Square._C8, Square._D8, Square._E8, Square._F8, Square._G8, Square._H8,
                Square._A7, Square._B7, Square._C7, Square._D7, Square._E7, Square._F7, Square._G7, Square._H7,
                Square._A6, Square._B6, Square._C6, Square._D6, Square._E6, Square._F6, Square._G6, Square._H6,
                Square._A5, Square._B5, Square._C5, Square._D5, Square._E5, Square._F5, Square._G5, Square._H5,
                Square._A4, Square._B4, Square._C4, Square._D4, Square._E4, Square._F4, Square._G4, Square._H4,
                Square._A3, Square._B3, Square._C3, Square._D3, Square._E3, Square._F3, Square._G3, Square._H3,
                Square._A2, Square._B2, Square._C2, Square._D2, Square._E2, Square._F2, Square._G2, Square._H2,
                Square._A1, Square._B1, Square._C1, Square._D1, Square._E1, Square._F1, Square._G1, Square._H1
        };
        BitSet seen = new BitSet(64);
        for (long sq : squares) {
            int idx = Square.Util.index(sq);
            seen.set(idx);
        }
        assertEquals(64, seen.cardinality());
    }
}
