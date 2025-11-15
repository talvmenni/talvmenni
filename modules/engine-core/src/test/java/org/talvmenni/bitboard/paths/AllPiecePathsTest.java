package org.talvmenni.bitboard.paths;

import org.junit.jupiter.api.Test;
import org.talvmenni.bitboard.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AllPiecePathsTest {

    private static final long[] FILE = { File._A, File._B, File._C, File._D, File._E, File._F, File._G, File._H };
    private static final long[] RANK = { Rank._1, Rank._2, Rank._3, Rank._4, Rank._5, Rank._6, Rank._7, Rank._8 };

    private static long rookPathsExpected(int f, int r) {
        long sq = FILE[f] & RANK[r];
        long fileMask = FILE[f];
        long rankMask = RANK[r];
        return (fileMask | rankMask) & ~sq;
    }

    private static long diagNWSE(int f, int r) {
        long mask = 0L;
        for (int ff = 0; ff < 8; ff++) {
            for (int rr = 0; rr < 8; rr++) {
                if ((ff - rr) == (f - r)) mask |= (FILE[ff] & RANK[rr]);
            }
        }
        return mask;
    }

    private static long diagNESW(int f, int r) {
        long mask = 0L;
        for (int ff = 0; ff < 8; ff++) {
            for (int rr = 0; rr < 8; rr++) {
                if ((ff + rr) == (f + r)) mask |= (FILE[ff] & RANK[rr]);
            }
        }
        return mask;
    }

    private static long bishopPathsExpected(int f, int r) {
        long sq = FILE[f] & RANK[r];
        return (diagNWSE(f, r) | diagNESW(f, r)) & ~sq;
    }

    private static long kingPathsExpected(int f, int r) {
        long expected = 0L;
        for (int df = -1; df <= 1; df++) {
            for (int dr = -1; dr <= 1; dr++) {
                if (df == 0 && dr == 0) continue;
                int ff = f + df, rr = r + dr;
                if (0 <= ff && ff < 8 && 0 <= rr && rr < 8) expected |= (FILE[ff] & RANK[rr]);
            }
        }
        return expected;
    }

    @Test
    void rooks_paths_all_squares() {
        Rook rooks = Rooks.create();
        for (int f = 0; f < 8; f++) {
            for (int r = 0; r < 8; r++) {
                long square = FILE[f] & RANK[r];
                assertEquals(rookPathsExpected(f, r), rooks.getPathsFrom(square), "rook paths mismatch at f="+f+",r="+r);
            }
        }
    }

    @Test
    void bishops_paths_all_squares() {
        Bishop bishops = Bishops.create();
        for (int f = 0; f < 8; f++) {
            for (int r = 0; r < 8; r++) {
                long square = FILE[f] & RANK[r];
                assertEquals(bishopPathsExpected(f, r), bishops.getPathsFrom(square), "bishop paths mismatch at f="+f+",r="+r);
            }
        }
    }

    @Test
    void queens_paths_all_squares() {
        Queen queens = Queens.create();
        Rook rooks = Rooks.create();
        Bishop bishops = Bishops.create();
        for (int f = 0; f < 8; f++) {
            for (int r = 0; r < 8; r++) {
                long square = FILE[f] & RANK[r];
                long expected = rooks.getPathsFrom(square) | bishops.getPathsFrom(square);
                assertEquals(expected, queens.getPathsFrom(square), "queen paths mismatch at f="+f+",r="+r);
            }
        }
    }

    @Test
    void kings_paths_all_squares() {
        King kings = Kings.create();
        for (int f = 0; f < 8; f++) {
            for (int r = 0; r < 8; r++) {
                long square = FILE[f] & RANK[r];
                assertEquals(kingPathsExpected(f, r), kings.getPathsFrom(square), "king paths mismatch at f="+f+",r="+r);
            }
        }
    }
}
