package org.talvmenni.bitboard.paths;

import org.junit.jupiter.api.Test;
import org.talvmenni.bitboard.Square;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PawnCapturePathsTest {

    @Test
    void white_pawn_from_e4_captures_d5_f5() {
        long expected = Square._D5 | Square._F5;
        assertEquals(expected, WhitePawnCapture._PATHS_FROM_E4);
    }

    @Test
    void white_pawn_from_a2_captures_b3_only() {
        long expected = Square._B3;
        assertEquals(expected, WhitePawnCapture._PATHS_FROM_A2);
    }

    @Test
    void black_pawn_from_e5_captures_d4_f4() {
        long expected = Square._D4 | Square._F4;
        assertEquals(expected, BlackPawnCapture._PATHS_FROM_E5);
    }

    @Test
    void black_pawn_from_h7_captures_g6_only() {
        long expected = Square._G6;
        assertEquals(expected, BlackPawnCapture._PATHS_FROM_H7);
    }
}
