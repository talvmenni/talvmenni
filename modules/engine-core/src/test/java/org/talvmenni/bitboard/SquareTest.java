/**
 * talvmenni - A distributed chess-engine implemented in Java(TM)
 * and against Sun Microsystems Jini/JavaSpaces(TM).
 *  
 * Copyright (C) 2004-2006 Ey�un Lamhauge and Ey�un Nielsen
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

package org.talvmenni.bitboard;

import org.junit.jupiter.api.Test;
import org.talvmenni.bitboard.Square;
import org.talvmenni.bitboard.Squares;

import static org.assertj.core.api.Assertions.*;



class SquareTest {

   private final String[] zeroPrefix = new String[64];

   public SquareTest() {
      for (int i= 0, j= 64; i < zeroPrefix.length; i++, j--) {
         StringBuffer zeroes= new StringBuffer();
         for (int k= 1; k < j; k++) {
            zeroes.append('0');
         }
         zeroPrefix[i]= zeroes.toString();
      }
   }
   @Test
   void shouldDeBruijnSequence() {
      assertThat((this.zeroPrefix[Long.toBinaryString(
                  Square.Util.DEBRUIJN64).length() - 1] + Long.toBinaryString(Square.Util.DEBRUIJN64))).isEqualTo("0000001111110111100111010111000110110100110010110000101010001001");
   }

   @Test
   void shouldDeBruijnIndex() {
      assertThat(Square.Util.deBruijn64Index(Square._A1)).isEqualTo(62);
      assertThat(Square.Util.deBruijn64Index(Square._A2)).isEqualTo(51);
      assertThat(Square.Util.deBruijn64Index(Square._A3)).isEqualTo(46);
      assertThat(Square.Util.deBruijn64Index(Square._A4)).isEqualTo(54);
      assertThat(Square.Util.deBruijn64Index(Square._A5)).isEqualTo(25);
      assertThat(Square.Util.deBruijn64Index(Square._A6)).isEqualTo(33);
      assertThat(Square.Util.deBruijn64Index(Square._A7)).isEqualTo(17);
      assertThat(Square.Util.deBruijn64Index(Square._A8)).isEqualTo(32);

      assertThat(Square.Util.deBruijn64Index(Square._B1)).isEqualTo(63);
      assertThat(Square.Util.deBruijn64Index(Square._B2)).isEqualTo(57);
      assertThat(Square.Util.deBruijn64Index(Square._B3)).isEqualTo(23);
      assertThat(Square.Util.deBruijn64Index(Square._B4)).isEqualTo(27);
      assertThat(Square.Util.deBruijn64Index(Square._B5)).isEqualTo(12);
      assertThat(Square.Util.deBruijn64Index(Square._B6)).isEqualTo(48);
      assertThat(Square.Util.deBruijn64Index(Square._B7)).isEqualTo(40);
      assertThat(Square.Util.deBruijn64Index(Square._B8)).isEqualTo(16);

      assertThat(Square.Util.deBruijn64Index(Square._C1)).isEqualTo(31);
      assertThat(Square.Util.deBruijn64Index(Square._C2)).isEqualTo(60);
      assertThat(Square.Util.deBruijn64Index(Square._C3)).isEqualTo(43);
      assertThat(Square.Util.deBruijn64Index(Square._C4)).isEqualTo(13);
      assertThat(Square.Util.deBruijn64Index(Square._C5)).isEqualTo(38);
      assertThat(Square.Util.deBruijn64Index(Square._C6)).isEqualTo(24);
      assertThat(Square.Util.deBruijn64Index(Square._C7)).isEqualTo(20);
      assertThat(Square.Util.deBruijn64Index(Square._C8)).isEqualTo(8);

      assertThat(Square.Util.deBruijn64Index(Square._D1)).isEqualTo(15);
      assertThat(Square.Util.deBruijn64Index(Square._D2)).isEqualTo(30);
      assertThat(Square.Util.deBruijn64Index(Square._D3)).isEqualTo(53);
      assertThat(Square.Util.deBruijn64Index(Square._D4)).isEqualTo(6);
      assertThat(Square.Util.deBruijn64Index(Square._D5)).isEqualTo(19);
      assertThat(Square.Util.deBruijn64Index(Square._D6)).isEqualTo(44);
      assertThat(Square.Util.deBruijn64Index(Square._D7)).isEqualTo(42);
      assertThat(Square.Util.deBruijn64Index(Square._D8)).isEqualTo(36);

      assertThat(Square.Util.deBruijn64Index(Square._E1)).isEqualTo(7);
      assertThat(Square.Util.deBruijn64Index(Square._E2)).isEqualTo(47);
      assertThat(Square.Util.deBruijn64Index(Square._E3)).isEqualTo(58);
      assertThat(Square.Util.deBruijn64Index(Square._E4)).isEqualTo(35);
      assertThat(Square.Util.deBruijn64Index(Square._E5)).isEqualTo(41);
      assertThat(Square.Util.deBruijn64Index(Square._E6)).isEqualTo(22);
      assertThat(Square.Util.deBruijn64Index(Square._E7)).isEqualTo(21);
      assertThat(Square.Util.deBruijn64Index(Square._E8)).isEqualTo(18);
   
      assertThat(Square.Util.deBruijn64Index(Square._F1)).isEqualTo(3);
      assertThat(Square.Util.deBruijn64Index(Square._F2)).isEqualTo(55);
      assertThat(Square.Util.deBruijn64Index(Square._F3)).isEqualTo(29);
      assertThat(Square.Util.deBruijn64Index(Square._F4)).isEqualTo(49);
      assertThat(Square.Util.deBruijn64Index(Square._F5)).isEqualTo(52);
      assertThat(Square.Util.deBruijn64Index(Square._F6)).isEqualTo(11);
      assertThat(Square.Util.deBruijn64Index(Square._F7)).isEqualTo(10);
      assertThat(Square.Util.deBruijn64Index(Square._F8)).isEqualTo(9);
   
      assertThat(Square.Util.deBruijn64Index(Square._G1)).isEqualTo(1);
      assertThat(Square.Util.deBruijn64Index(Square._G2)).isEqualTo(59);
      assertThat(Square.Util.deBruijn64Index(Square._G3)).isEqualTo(14);
      assertThat(Square.Util.deBruijn64Index(Square._G4)).isEqualTo(56);
      assertThat(Square.Util.deBruijn64Index(Square._G5)).isEqualTo(26);
      assertThat(Square.Util.deBruijn64Index(Square._G6)).isEqualTo(37);
      assertThat(Square.Util.deBruijn64Index(Square._G7)).isEqualTo(5);
      assertThat(Square.Util.deBruijn64Index(Square._G8)).isEqualTo(4);
   
      assertThat(Square.Util.deBruijn64Index(Square._H1)).isEqualTo(0);
      assertThat(Square.Util.deBruijn64Index(Square._H2)).isEqualTo(61);
      assertThat(Square.Util.deBruijn64Index(Square._H3)).isEqualTo(39);
      assertThat(Square.Util.deBruijn64Index(Square._H4)).isEqualTo(28);
      assertThat(Square.Util.deBruijn64Index(Square._H5)).isEqualTo(45);
      assertThat(Square.Util.deBruijn64Index(Square._H6)).isEqualTo(50);
      assertThat(Square.Util.deBruijn64Index(Square._H7)).isEqualTo(2);
      assertThat(Square.Util.deBruijn64Index(Square._H8)).isEqualTo(34);
   
   }
   
   @Test
   void shouldA1() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._A1).length() - 1] + Long.toBinaryString(Square._A1))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "10000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.A1)).isEqualTo(Square._A1);
   }

   @Test
   void shouldA2() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._A2).length() - 1] + Long.toBinaryString(Square._A2))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "10000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.A2)).isEqualTo(Square._A2);
   }

   @Test
   void shouldA3() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._A3).length() - 1] + Long.toBinaryString(Square._A3))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "10000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.A3)).isEqualTo(Square._A3);
   }

   @Test
   void shouldA4() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._A4).length() - 1] + Long.toBinaryString(Square._A4))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "10000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.A4)).isEqualTo(Square._A4);
   }

   @Test
   void shouldA5() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._A5).length() - 1] + Long.toBinaryString(Square._A5))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "10000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.A5)).isEqualTo(Square._A5);
   }

   @Test
   void shouldA6() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._A6).length() - 1] + Long.toBinaryString(Square._A6))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "10000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.A6)).isEqualTo(Square._A6);
   }

   @Test
   void shouldA7() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._A7).length() - 1] + Long.toBinaryString(Square._A7))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "10000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.A7)).isEqualTo(Square._A7);
   }

   @Test
   void shouldA8() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._A8).length() - 1] + Long.toBinaryString(Square._A8))).isEqualTo(""
                  + //
                  "10000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.A8)).isEqualTo(Square._A8);
   }

   @Test
   void shouldB1() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._B1).length() - 1] + Long.toBinaryString(Square._B1))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "01000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.B1)).isEqualTo(Square._B1);
   }

   @Test
   void shouldB2() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._B2).length() - 1] + Long.toBinaryString(Square._B2))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "01000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.B2)).isEqualTo(Square._B2);
   }

   @Test
   void shouldB3() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._B3).length() - 1] + Long.toBinaryString(Square._B3))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "01000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.B3)).isEqualTo(Square._B3);
   }

   @Test
   void shouldB4() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._B4).length() - 1] + Long.toBinaryString(Square._B4))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "01000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.B4)).isEqualTo(Square._B4);
   }

   @Test
   void shouldB5() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._B5).length() - 1] + Long.toBinaryString(Square._B5))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "01000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.B5)).isEqualTo(Square._B5);
   }

   @Test
   void shouldB6() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._B6).length() - 1] + Long.toBinaryString(Square._B6))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "01000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.B6)).isEqualTo(Square._B6);
   }

   @Test
   void shouldB7() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._B7).length() - 1] + Long.toBinaryString(Square._B7))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "01000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.B7)).isEqualTo(Square._B7);
   }

   @Test
   void shouldB8() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._B8).length() - 1] + Long.toBinaryString(Square._B8))).isEqualTo(""
                  + //
                  "01000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.B8)).isEqualTo(Square._B8);
   }

   @Test
   void shouldC1() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._C1).length() - 1] + Long.toBinaryString(Square._C1))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00100000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.C1)).isEqualTo(Square._C1);
   }

   @Test
   void shouldC2() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._C2).length() - 1] + Long.toBinaryString(Square._C2))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00100000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.C2)).isEqualTo(Square._C2);
   }

   @Test
   void shouldC3() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._C3).length() - 1] + Long.toBinaryString(Square._C3))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00100000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.C3)).isEqualTo(Square._C3);
   }

   @Test
   void shouldC4() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._C4).length() - 1] + Long.toBinaryString(Square._C4))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00100000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.C4)).isEqualTo(Square._C4);
   }

   @Test
   void shouldC5() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._C5).length() - 1] + Long.toBinaryString(Square._C5))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00100000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.C5)).isEqualTo(Square._C5);
   }

   @Test
   void shouldC6() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._C6).length() - 1] + Long.toBinaryString(Square._C6))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00100000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.C6)).isEqualTo(Square._C6);
   }

   @Test
   void shouldC7() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._C7).length() - 1] + Long.toBinaryString(Square._C7))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00100000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.C7)).isEqualTo(Square._C7);
   }

   @Test
   void shouldC8() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._C8).length() - 1] + Long.toBinaryString(Square._C8))).isEqualTo(""
                  + //
                  "00100000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.C8)).isEqualTo(Square._C8);
   }

   @Test
   void shouldD1() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._D1).length() - 1] + Long.toBinaryString(Square._D1))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00010000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.D1)).isEqualTo(Square._D1);
   }

   @Test
   void shouldD2() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._D2).length() - 1] + Long.toBinaryString(Square._D2))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00010000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.D2)).isEqualTo(Square._D2);
   }

   @Test
   void shouldD3() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._D3).length() - 1] + Long.toBinaryString(Square._D3))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00010000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.D3)).isEqualTo(Square._D3);
   }

   @Test
   void shouldD4() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._D4).length() - 1] + Long.toBinaryString(Square._D4))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00010000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.D4)).isEqualTo(Square._D4);
   }

   @Test
   void shouldD5() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._D5).length() - 1] + Long.toBinaryString(Square._D5))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00010000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.D5)).isEqualTo(Square._D5);
   }

   @Test
   void shouldD6() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._D6).length() - 1] + Long.toBinaryString(Square._D6))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00010000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.D6)).isEqualTo(Square._D6);
   }

   @Test
   void shouldD7() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._D7).length() - 1] + Long.toBinaryString(Square._D7))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00010000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.D7)).isEqualTo(Square._D7);
   }

   @Test
   void shouldD8() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._D8).length() - 1] + Long.toBinaryString(Square._D8))).isEqualTo(""
                  + //
                  "00010000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.D8)).isEqualTo(Square._D8);
   }

   @Test
   void shouldE1() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._E1).length() - 1] + Long.toBinaryString(Square._E1))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00001000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.E1)).isEqualTo(Square._E1);
   }

   @Test
   void shouldE2() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._E2).length() - 1] + Long.toBinaryString(Square._E2))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00001000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.E2)).isEqualTo(Square._E2);
   }

   @Test
   void shouldE3() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._E3).length() - 1] + Long.toBinaryString(Square._E3))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00001000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.E3)).isEqualTo(Square._E3);
   }

   @Test
   void shouldE4() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._E4).length() - 1] + Long.toBinaryString(Square._E4))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00001000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.E4)).isEqualTo(Square._E4);
   }

   @Test
   void shouldE5() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._E5).length() - 1] + Long.toBinaryString(Square._E5))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00001000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.E5)).isEqualTo(Square._E5);
   }

   @Test
   void shouldE6() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._E6).length() - 1] + Long.toBinaryString(Square._E6))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00001000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.E6)).isEqualTo(Square._E6);
   }

   @Test
   void shouldE7() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._E7).length() - 1] + Long.toBinaryString(Square._E7))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00001000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.E7)).isEqualTo(Square._E7);
   }

   @Test
   void shouldE8() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._E8).length() - 1] + Long.toBinaryString(Square._E8))).isEqualTo(""
                  + //
                  "00001000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.E8)).isEqualTo(Square._E8);
   }

   @Test
   void shouldF1() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._F1).length() - 1] + Long.toBinaryString(Square._F1))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000100");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.F1)).isEqualTo(Square._F1);
   }

   @Test
   void shouldF2() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._F2).length() - 1] + Long.toBinaryString(Square._F2))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000100"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.F2)).isEqualTo(Square._F2);
   }

   @Test
   void shouldF3() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._F3).length() - 1] + Long.toBinaryString(Square._F3))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000100"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.F3)).isEqualTo(Square._F3);
   }

   @Test
   void shouldF4() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._F4).length() - 1] + Long.toBinaryString(Square._F4))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000100"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.F4)).isEqualTo(Square._F4);
   }

   @Test
   void shouldF5() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._F5).length() - 1] + Long.toBinaryString(Square._F5))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000100"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.F5)).isEqualTo(Square._F5);
   }

   @Test
   void shouldF6() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._F6).length() - 1] + Long.toBinaryString(Square._F6))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000100"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.F6)).isEqualTo(Square._F6);
   }

   @Test
   void shouldF7() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._F7).length() - 1] + Long.toBinaryString(Square._F7))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000100"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.F7)).isEqualTo(Square._F7);
   }

   @Test
   void shouldF8() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._F8).length() - 1] + Long.toBinaryString(Square._F8))).isEqualTo(""
                  + //
                  "00000100"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.F8)).isEqualTo(Square._F8);
   }

   @Test
   void shouldG1() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._G1).length() - 1] + Long.toBinaryString(Square._G1))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000010");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.G1)).isEqualTo(Square._G1);
   }

   @Test
   void shouldG2() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._G2).length() - 1] + Long.toBinaryString(Square._G2))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000010"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.G2)).isEqualTo(Square._G2);
   }

   @Test
   void shouldG3() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._G3).length() - 1] + Long.toBinaryString(Square._G3))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000010"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.G3)).isEqualTo(Square._G3);
   }

   @Test
   void shouldG4() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._G4).length() - 1] + Long.toBinaryString(Square._G4))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000010"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.G4)).isEqualTo(Square._G4);
   }

   @Test
   void shouldG5() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._G5).length() - 1] + Long.toBinaryString(Square._G5))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000010"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.G5)).isEqualTo(Square._G5);
   }

   @Test
   void shouldG6() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._G6).length() - 1] + Long.toBinaryString(Square._G6))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000010"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.G6)).isEqualTo(Square._G6);
   }

   @Test
   void shouldG7() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._G7).length() - 1] + Long.toBinaryString(Square._G7))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000010"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.G7)).isEqualTo(Square._G7);
   }

   @Test
   void shouldG8() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._G8).length() - 1] + Long.toBinaryString(Square._G8))).isEqualTo(""
                  + //
                  "00000010"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.G8)).isEqualTo(Square._G8);
   }

   @Test
   void shouldH1() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._H1).length() - 1] + Long.toBinaryString(Square._H1))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000001");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.H1)).isEqualTo(Square._H1);
   }

   @Test
   void shouldH2() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._H2).length() - 1] + Long.toBinaryString(Square._H2))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000001"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.H2)).isEqualTo(Square._H2);
   }

   @Test
   void shouldH3() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._H3).length() - 1] + Long.toBinaryString(Square._H3))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000001"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.H3)).isEqualTo(Square._H3);
   }

   @Test
   void shouldH4() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._H4).length() - 1] + Long.toBinaryString(Square._H4))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000001"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.H4)).isEqualTo(Square._H4);
   }

   @Test
   void shouldH5() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._H5).length() - 1] + Long.toBinaryString(Square._H5))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000001"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.H5)).isEqualTo(Square._H5);
   }

   @Test
   void shouldH6() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._H6).length() - 1] + Long.toBinaryString(Square._H6))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000001"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.H6)).isEqualTo(Square._H6);
   }

   @Test
   void shouldH7() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._H7).length() - 1] + Long.toBinaryString(Square._H7))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000001"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.H7)).isEqualTo(Square._H7);
   }

   @Test
   void shouldH8() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._H8).length() - 1] + Long.toBinaryString(Square._H8))).isEqualTo(""
                  + //
                  "00000001"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
      Square square= Squares.create();
      assertThat(square.getSquare(Square.H8)).isEqualTo(Square._H8);
   }

   @Test
   void shouldEmptyBoard() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._EMPTY_BOARD).length() - 1] + Long
                  .toBinaryString(Square._EMPTY_BOARD))).isEqualTo(""
                  + //
                  "00000000"
                  + // A8-H8
                  "00000000"
                  + // A7-H7
                  "00000000"
                  + // A6-H6
                  "00000000"
                  + // A5-H5
                  "00000000"
                  + // A4-H4
                  "00000000"
                  + // A3-H3
                  "00000000"
                  + // A2-H2
                  "00000000");
   }

   @Test
   void shouldFullBoard() {
      assertThat(// A1-H1
            (this.zeroPrefix[Long.toBinaryString(
                  Square._FULL_BOARD).length() - 1] + Long
                  .toBinaryString(Square._FULL_BOARD))).isEqualTo(""
                  + //
                  "11111111"
                  + // A8-H8
                  "11111111"
                  + // A7-H7
                  "11111111"
                  + // A6-H6
                  "11111111"
                  + // A5-H5
                  "11111111"
                  + // A4-H4
                  "11111111"
                  + // A3-H3
                  "11111111"
                  + // A2-H2
                  "11111111");
   }

}

