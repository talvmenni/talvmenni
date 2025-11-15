/**
 * talvmenni - A distributed chess-engine implemented in Java(TM)
 * and against Sun Microsystems Jini/JavaSpaces(TM).
 *  
 * Copyright (C) 2004-2006 Eydhun Lamhauge and Eydhun Nielsen
 * 
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or
 * implied. See the License for the specific language governing
 * permissions and limitations under the License. 
 */

package org.talvmenni.knowledge;

import org.junit.jupiter.api.Test;
import org.talvmenni.bitboard.Rank;
import org.talvmenni.bitboard.Square;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

import static org.assertj.core.api.Assertions.*;

class PositionTest {

    private final String[] zeroPrefix = new String[64];

    public PositionTest() {
        for (int i = 0, j = 64; i < zeroPrefix.length; i++, j--) {
            StringBuilder zeroes = new StringBuilder();
            for (int k = 1; k < j; k++) {
                zeroes.append('0');
            }
            zeroPrefix[i] = zeroes.toString();
        }
    }

    @Test
    void shouldCreateInitialPosition() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class);
        
        assertThat(p.getWhite().kings ^ Square._E1)
                .as("White king should be on e1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().queens ^ Square._D1)
                .as("White queen should be on d1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().rooks ^ (Square._A1 | Square._H1))
                .as("White rooks should be on a1 and h1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().bishops ^ (Square._C1 | Square._F1))
                .as("White bishops should be on c1 and f1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().knights ^ (Square._B1 | Square._G1))
                .as("White knigths should be on b1 and g1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().pawns ^ Rank._2)
                .as("White pawns should be on 2nd rank!")
                .isEqualTo(0L);

        assertThat(p.getBlack().kings ^ Square._E8)
                .as("Black king should be on e8!")
                .isEqualTo(0L);
        assertThat(p.getBlack().queens ^ Square._D8)
                .as("Black queen should be on d8!")
                .isEqualTo(0L);
        assertThat(p.getBlack().rooks ^ (Square._A8 | Square._H8))
                .as("Black rooks should be on a8 and h8!")
                .isEqualTo(0L);
        assertThat(p.getBlack().bishops ^ (Square._C8 | Square._F8))
                .as("Black bishops should be on c8 and f8!")
                .isEqualTo(0L);
        assertThat(p.getBlack().knights ^ (Square._B8 | Square._G8))
                .as("Black knigths should be on b8 and g8!")
                .isEqualTo(0L);
        assertThat(p.getBlack().pawns ^ Rank._7)
                .as("Black pawns should be on 7th rank!")
                .isEqualTo(0L);
    }

    @Test
    void shouldIterateAllPieces() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class);
        Iterator allWhitePieces = p.getWhite().allPiecesIterator();
        long piece;

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._H1)
                .as("Piece should be on H1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isRook(piece))
                .as("And the piece should be a rook")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._G1)
                .as("Piece should be on G1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isKnight(piece))
                .as("And the piece should be a knight")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._F1)
                .as("Piece should be on F1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isBishop(piece))
                .as("And the piece should be a bishop")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._E1)
                .as("Piece should be on E1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isKing(piece))
                .as("And the piece should be a king")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._D1)
                .as("Piece should be on D1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isQueen(piece))
                .as("And the piece should be a queen")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._C1)
                .as("Piece should be on C1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isBishop(piece))
                .as("And the piece should be a bishop")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._B1)
                .as("Piece should be on B1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isKnight(piece))
                .as("And the piece should be a knight")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._A1)
                .as("Piece should be on A1!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isRook(piece))
                .as("And the piece should be a rook")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._H2)
                .as("Piece should be on H2!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isPawn(piece))
                .as("And the piece should be a pawn")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._G2)
                .as("Piece should be on G2!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isPawn(piece))
                .as("And the piece should be a pawn")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._F2)
                .as("Piece should be on F2!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isPawn(piece))
                .as("And the piece should be a pawn")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._E2)
                .as("Piece should be on E2!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isPawn(piece))
                .as("And the piece should be a pawn")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._D2)
                .as("Piece should be on D2!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isPawn(piece))
                .as("And the piece should be a pawn")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._C2)
                .as("Piece should be on C2!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isPawn(piece))
                .as("And the piece should be a pawn")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._B2)
                .as("Piece should be on B2!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isPawn(piece))
                .as("And the piece should be a pawn")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isTrue();
        piece = ((Long) allWhitePieces.next()).longValue();
        assertThat(piece ^ Square._A2)
                .as("Piece should be on A2!")
                .isEqualTo(0L);
        assertThat(p.getWhite().isPawn(piece))
                .as("And the piece should be a pawn")
                .isTrue();

        assertThat(allWhitePieces.hasNext()).isFalse();
    }

    @Test
    void shouldDetectPawnsAtInitialPosition() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class);
        assertThat(p.getWhite().isPawn(Square._A2)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._A7)).as("Should be black pawn").isTrue();
        assertThat(p.getWhite().isPawn(Square._B2)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._B7)).as("Should be black pawn").isTrue();
        assertThat(p.getWhite().isPawn(Square._C2)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._C7)).as("Should be black pawn").isTrue();
        assertThat(p.getWhite().isPawn(Square._D2)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._D7)).as("Should be black pawn").isTrue();
        assertThat(p.getWhite().isPawn(Square._E2)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._E7)).as("Should be black pawn").isTrue();
        assertThat(p.getWhite().isPawn(Square._F2)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._F7)).as("Should be black pawn").isTrue();
        assertThat(p.getWhite().isPawn(Square._G2)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._G7)).as("Should be black pawn").isTrue();
        assertThat(p.getWhite().isPawn(Square._H2)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._H7)).as("Should be black pawn").isTrue();
    }

    @Test
    void shouldDetectKingsAtInitialPosition() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class);
        assertThat(p.getWhite().isKing(Square._E1)).as("Should be white king").isTrue();
        assertThat(p.getWhite().isKing(Square._A1)).as("Should not be white king").isFalse();
        assertThat(p.getBlack().isKing(Square._E8)).as("Should be black king").isTrue();
        assertThat(p.getBlack().isKing(Square._A1)).as("Should not be black king").isFalse();
    }

    @Test
    void shouldDetectQueensAtInitialPosition() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class);
        assertThat(p.getWhite().isQueen(Square._D1)).as("Should be white queen").isTrue();
        assertThat(p.getWhite().isQueen(Square._A1)).as("Should not be white queen").isFalse();
        assertThat(p.getBlack().isQueen(Square._D8)).as("Should be black queen").isTrue();
        assertThat(p.getBlack().isQueen(Square._A1)).as("Should not be black queen").isFalse();
    }

    @Test
    void shouldDetectRooksAtInitialPosition() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class);
        assertThat(p.getWhite().isRook(Square._A1)).as("Should be white rook").isTrue();
        assertThat(p.getWhite().isRook(Square._H1)).as("Should be white rook").isTrue();
        assertThat(p.getBlack().isRook(Square._A8)).as("Should be black rook").isTrue();
        assertThat(p.getBlack().isRook(Square._H8)).as("Should be black rook").isTrue();
    }

    @Test
    void shouldDetectBishopsAtInitialPosition() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class);
        assertThat(p.getWhite().isBishop(Square._C1)).as("Should be white bishop").isTrue();
        assertThat(p.getWhite().isBishop(Square._F1)).as("Should be white bishop").isTrue();
        assertThat(p.getBlack().isBishop(Square._C8)).as("Should be black bishop").isTrue();
        assertThat(p.getBlack().isBishop(Square._F8)).as("Should be black bishop").isTrue();
    }

    @Test
    void shouldDetectKnightsAtInitialPosition() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class);
        assertThat(p.getWhite().isKnight(Square._B1)).as("Should be white knight").isTrue();
        assertThat(p.getWhite().isKnight(Square._G1)).as("Should be white knight").isTrue();
        assertThat(p.getBlack().isKnight(Square._B8)).as("Should be black knight").isTrue();
        assertThat(p.getBlack().isKnight(Square._G8)).as("Should be black knight").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterA2A4() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._A2, Square._A4, Position.PromotionPiece.NONE));
        assertThat(p.getWhite().isEnpassant(Square._A3)).as("Should be enpassant square").isTrue();
        assertThat(p.getWhite().isEnpassant(Square._A4)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterB2B4() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._B2, Square._B4, Position.PromotionPiece.NONE));
        assertThat(p.getWhite().isEnpassant(Square._B3)).as("Should be enpassant square").isTrue();
        assertThat(p.getWhite().isEnpassant(Square._B4)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterC2C4() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._C2, Square._C4, Position.PromotionPiece.NONE));
        assertThat(p.getWhite().isEnpassant(Square._C3)).as("Should be enpassant square").isTrue();
        assertThat(p.getWhite().isEnpassant(Square._C4)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterD2D4() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._D2, Square._D4, Position.PromotionPiece.NONE));
        assertThat(p.getWhite().isEnpassant(Square._D3)).as("Should be enpassant square").isTrue();
        assertThat(p.getWhite().isEnpassant(Square._D4)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterE2E4() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._E2, Square._E4, Position.PromotionPiece.NONE));
        assertThat(p.getWhite().isEnpassant(Square._E3)).as("Should be enpassant square").isTrue();
        assertThat(p.getWhite().isEnpassant(Square._E4)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterF2F4() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._F2, Square._F4, Position.PromotionPiece.NONE));
        assertThat(p.getWhite().isEnpassant(Square._F3)).as("Should be enpassant square").isTrue();
        assertThat(p.getWhite().isEnpassant(Square._F4)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterG2G4() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._G2, Square._G4, Position.PromotionPiece.NONE));
        assertThat(p.getWhite().isEnpassant(Square._G3)).as("Should be enpassant square").isTrue();
        assertThat(p.getWhite().isEnpassant(Square._G4)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterH2H4() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._H2, Square._H4, Position.PromotionPiece.NONE));
        assertThat(p.getWhite().isEnpassant(Square._H3)).as("Should be enpassant square").isTrue();
        assertThat(p.getWhite().isEnpassant(Square._H4)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterA7A5() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._A7, Square._A5, Position.PromotionPiece.NONE));
        assertThat(p.getBlack().isEnpassant(Square._A6)).as("Should be enpassant square").isTrue();
        assertThat(p.getBlack().isEnpassant(Square._A5)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterB7B5() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._B7, Square._B5, Position.PromotionPiece.NONE));
        assertThat(p.getBlack().isEnpassant(Square._B6)).as("Should be enpassant square").isTrue();
        assertThat(p.getBlack().isEnpassant(Square._B5)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterC7C5() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._C7, Square._C5, Position.PromotionPiece.NONE));
        assertThat(p.getBlack().isEnpassant(Square._C6)).as("Should be enpassant square").isTrue();
        assertThat(p.getBlack().isEnpassant(Square._C5)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterD7D5() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._D7, Square._D5, Position.PromotionPiece.NONE));
        assertThat(p.getBlack().isEnpassant(Square._D6)).as("Should be enpassant square").isTrue();
        assertThat(p.getBlack().isEnpassant(Square._D5)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterE7E5() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._E7, Square._E5, Position.PromotionPiece.NONE));
        assertThat(p.getBlack().isEnpassant(Square._E6)).as("Should be enpassant square").isTrue();
        assertThat(p.getBlack().isEnpassant(Square._E5)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterF7F5() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._F7, Square._F5, Position.PromotionPiece.NONE));
        assertThat(p.getBlack().isEnpassant(Square._F6)).as("Should be enpassant square").isTrue();
        assertThat(p.getBlack().isEnpassant(Square._F5)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterG7G5() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._G7, Square._G5, Position.PromotionPiece.NONE));
        assertThat(p.getBlack().isEnpassant(Square._G6)).as("Should be enpassant square").isTrue();
        assertThat(p.getBlack().isEnpassant(Square._G5)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldSetEnpassantAfterH7H5() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.createInitial(ImmutablePosition.class)
                .move(new Position.Move(Square._H7, Square._H5, Position.PromotionPiece.NONE));
        assertThat(p.getBlack().isEnpassant(Square._H6)).as("Should be enpassant square").isTrue();
        assertThat(p.getBlack().isEnpassant(Square._H5)).as("Should be enpassant square").isTrue();
    }

    @Test
    void shouldExecuteEnpassantCapture() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {
        Position p = Position.Factory.create(
                ImmutablePosition.class,
                Position.AuxiliaryState.NO_AUXILIARY_STATE,
                Square._H1, // whiteKings
                Square._EMPTY_BOARD, // whiteQueens
                Square._EMPTY_BOARD, // whiteRooks
                Square._EMPTY_BOARD, // whiteBishops
                Square._EMPTY_BOARD, // whiteKnights
                Square._C5, // whitePawns
                Square._EMPTY_BOARD, // whiteCastling
                Square._EMPTY_BOARD, // whiteEnpassant
                Square._H8, // blackKings
                Square._EMPTY_BOARD, // blackQueens
                Square._EMPTY_BOARD, // blackRooks
                Square._EMPTY_BOARD, // blackBishops
                Square._EMPTY_BOARD, // blackKnights
                Square._D7, // blackPawns
                Square._EMPTY_BOARD, // blackCastling
                Square._EMPTY_BOARD // blackEnpassant
        );

        assertThat(p.getWhite().isPawn(Square._C5)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._D7)).as("Should be black pawn").isTrue();

        assertThat(p.getBlack().isEnpassant(Square._D6)).as("Should not be enpassant square").isFalse();
        assertThat(p.getBlack().isEnpassant(Square._D5)).as("Should not be enpassant square").isFalse();

        p = p.move(new Position.Move(Square._D7, Square._D5, Position.PromotionPiece.NONE));

        assertThat(p.getWhite().isPawn(Square._C5)).as("Should be white pawn").isTrue();
        assertThat(p.getBlack().isPawn(Square._D5)).as("Should be black pawn").isTrue();

        assertThat(p.getBlack().isEnpassant(Square._D6)).as("Should be enpassant square").isTrue();
        assertThat(p.getBlack().isEnpassant(Square._D5)).as("Should be enpassant square").isTrue();

        p = p.move(new Position.Move(Square._C5, Square._D6, Position.PromotionPiece.NONE));

        assertThat(p.getWhite().isPawn(Square._D6)).as("Should be white pawn").isTrue();

        assertThat(p.getBlack().pawnsIterator().hasNext())
                .as("Should be no black pawn left")
                .isFalse();

        assertThat(p.getBlack().isEnpassant(Square._D6)).as("Should not be enpassant square").isFalse();
        assertThat(p.getBlack().isEnpassant(Square._D5)).as("Should not be enpassant square").isFalse();
    }

    @Test
    void shouldCalculateAllAttackedSquaresOnInitialBoard()
            throws IllegalArgumentException, SecurityException,
            InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {

        long attacks;
        Position p = Position.Factory.createInitial(ImmutablePosition.class);

        attacks = p.getWhite().getAllCaptureMovesAttackedSquares();
        assertThat(this.zeroPrefix[Long.toBinaryString(attacks).length() - 1] 
                + Long.toBinaryString(attacks))
                .isEqualTo(
                        "00000000" + // A8-H8
                        "00000000" + // A7-H7
                        "00000000" + // A6-H6
                        "00000000" + // A5-H5
                        "00000000" + // A4-H4
                        "10100101" + // A3-H3
                        "00000000" + // A2-H2
                        "00000000"); // A1-H1

        attacks = p.getBlack().getAllCaptureMovesAttackedSquares();
        assertThat(this.zeroPrefix[Long.toBinaryString(attacks).length() - 1] 
                + Long.toBinaryString(attacks))
                .isEqualTo(
                        "00000000" + // A8-H8
                        "00000000" + // A7-H7
                        "10100101" + // A6-H6
                        "00000000" + // A5-H5
                        "00000000" + // A4-H4
                        "00000000" + // A3-H3
                        "00000000" + // A2-H2
                        "00000000"); // A1-H1
    }

    @Test
    void shouldCalculateAllAttackedSquaresForKings() {
        long attacks;
        Position p = Position.Factory.create(
                false,
                false,
                Position.AuxiliaryState.NO_AUXILIARY_STATE,
                Square._F3, // whiteKings
                Square._EMPTY_BOARD, // whiteQueens
                Square._EMPTY_BOARD, // whiteRooks
                Square._EMPTY_BOARD, // whiteBishops
                Square._EMPTY_BOARD, // whiteKnights
                Square._EMPTY_BOARD, // whitePawns
                Square._EMPTY_BOARD, // whiteCastling
                Square._EMPTY_BOARD, // whiteEnpassant
                Square._C6, // blackKings
                Square._EMPTY_BOARD, // blackQueens
                Square._EMPTY_BOARD, // blackRooks
                Square._EMPTY_BOARD, // blackBishops
                Square._EMPTY_BOARD, // blackKnights
                Square._EMPTY_BOARD, // blackPawns
                Square._EMPTY_BOARD, // blackCastling
                Square._EMPTY_BOARD // blackEnpassant
        );

        attacks = p.getWhite().getAllCaptureMovesAttackedSquares();
        assertThat(this.zeroPrefix[Long.toBinaryString(attacks).length() - 1] 
                + Long.toBinaryString(attacks))
                .isEqualTo(
                        "00000000" + // A8-H8
                        "00000000" + // A7-H7
                        "00000000" + // A6-H6
                        "00000000" + // A5-H5
                        "00001110" + // A4-H4
                        "00001010" + // A3-H3
                        "00001110" + // A2-H2
                        "00000000"); // A1-H1

        attacks = p.getBlack().getAllCaptureMovesAttackedSquares();
        assertThat(this.zeroPrefix[Long.toBinaryString(attacks).length() - 1] 
                + Long.toBinaryString(attacks))
                .isEqualTo(
                        "00000000" + // A8-H8
                        "01110000" + // A7-H7
                        "01010000" + // A6-H6
                        "01110000" + // A5-H5
                        "00000000" + // A4-H4
                        "00000000" + // A3-H3
                        "00000000" + // A2-H2
                        "00000000"); // A1-H1
    }

    @Test
    void shouldTestPositionEquality() throws IllegalArgumentException,
            SecurityException, InstantiationException, IllegalAccessException,
            InvocationTargetException, NoSuchMethodException {

        Position p1 = Position.Factory.createInitial(ImmutablePosition.class);
        Position p2 = Position.Factory.createInitial(MutablePosition.class);

        assertThat(p1).isEqualTo(p2);
        assertThat(p1.hashCode())
                .as("HashCode should also be equal...")
                .isEqualTo(p2.hashCode());

        p1 = p1.move(new Position.Move(Square._D2, Square._D4, Position.PromotionPiece.NONE));
        p2 = p2.move(new Position.Move(Square._D2, Square._D4, Position.PromotionPiece.NONE));

        assertThat(p1).isEqualTo(p2);
        assertThat(p1.hashCode())
                .as("HashCode should also be equal...")
                .isEqualTo(p2.hashCode());

        p1 = p1.getImmutable();
        p2 = p2.getImmutable();

        assertThat(p1).isEqualTo(p2);
        assertThat(p1.hashCode())
                .as("HashCode should also be equal...")
                .isEqualTo(p2.hashCode());

        p1 = p1.getMutable();
        p2 = p2.getMutable();

        assertThat(p1).isEqualTo(p2);
        assertThat(p1.hashCode())
                .as("HashCode should also be equal...")
                .isEqualTo(p2.hashCode());

        assertThat(p1.equals(p2)).as("Should be equal...").isTrue();
        assertThat(p2.equals(p1)).as("Should be equal...").isTrue();

        p1 = p1.move(new Position.Move(Square._D7, Square._D5, Position.PromotionPiece.NONE));

        assertThat(p1.equals(p2)).as("Should not be equal...").isFalse();
        assertThat(p1.hashCode())
                .as("HashCode should also not be equal...")
                .isNotEqualTo(p2.hashCode());
    }
}
