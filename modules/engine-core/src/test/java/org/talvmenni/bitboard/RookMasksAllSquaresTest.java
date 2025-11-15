package org.talvmenni.bitboard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RookMasksAllSquaresTest {

    private static final long[] FILE = { File._A, File._B, File._C, File._D, File._E, File._F, File._G, File._H };
    private static final long[] RANK = { Rank._1, Rank._2, Rank._3, Rank._4, Rank._5, Rank._6, Rank._7, Rank._8 };

    @Test
    void masks_match_expected_for_all_64_squares() {
        RookMask masks = RookMasks.create();
        for (int f = 0; f < 8; f++) {
            for (int r = 0; r < 8; r++) {
                long square = FILE[f] & RANK[r];

                long east2westExpected = 0L;
                for (int i = 0; i <= f; i++) east2westExpected |= FILE[i];
                long west2eastExpected = 0L;
                for (int i = f; i < 8; i++) west2eastExpected |= FILE[i];
                long north2southExpected = 0L;
                for (int i = 0; i <= r; i++) north2southExpected |= RANK[i];
                long south2northExpected = 0L;
                for (int i = r; i < 8; i++) south2northExpected |= RANK[i];

                assertEquals(east2westExpected, masks.getEast2WestMaskFrom(square), "E2W mismatch at f="+f+",r="+r);
                assertEquals(west2eastExpected, masks.getWest2EastMaskFrom(square), "W2E mismatch at f="+f+",r="+r);
                assertEquals(north2southExpected, masks.getNorth2SouthMaskFrom(square), "N2S mismatch at f="+f+",r="+r);
                assertEquals(south2northExpected, masks.getSouth2NorthMaskFrom(square), "S2N mismatch at f="+f+",r="+r);
            }
        }
    }
}
