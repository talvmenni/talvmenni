package org.talvmenni.bitboard.paths;

import org.junit.jupiter.api.Test;
import org.talvmenni.bitboard.Square;

import static org.junit.jupiter.api.Assertions.assertEquals;

class KnightPathsTest {

    @Test
    void from_center_d4_has_8_targets() {
        long expected = Square._B3 | Square._B5 | Square._C2 | Square._C6 |
                Square._E2 | Square._E6 | Square._F3 | Square._F5;
        assertEquals(expected, Knight._PATHS_FROM_D4);
    }

    @Test
    void from_corner_a1_has_2_targets() {
        long expected = Square._B3 | Square._C2;
        assertEquals(expected, Knight._PATHS_FROM_A1);
    }
}
