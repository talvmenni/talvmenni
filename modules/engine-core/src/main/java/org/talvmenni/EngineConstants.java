/**
 * talvmenni - A distributed chess-engine implemented in Java(TM)
 * and against Sun Microsystems Jini/JavaSpaces(TM)
 *  
 * Copyright (C) 2004-2006 Eyðun Lamhauge and Eyðun Nielsen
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

package org.talvmenni;

/**
 * Engine configuration constants.
 * <p>
 * These constants define default values for various engine parameters including
 * search depth, cache sizes, and algorithm-specific settings.
 */
public final class EngineConstants {

   /**
    * Engine name.
    */
   public static final String NAME = "Talvmenni";

   /**
    * Engine version.
    */
   public static final String VERSION = "2.0.0-SNAPSHOT";

   /**
    * Minimum time in milliseconds before making a move.
    * <p>
    * Default: 0 (no delay). Set to ~600ms when playing as human on FICS or ICC.
    */
   public static long MINIMUM_MOVE_DELAY = 0;

   /**
    * Default ply (search depth).
    * <p>
    * This determines how many moves ahead the engine will search.
    */
   public static int PLY = 6;

   /**
    * Null move reduction depth.
    * <p>
    * Number of plies to reduce when performing null move pruning.
    */
   public static final int NULL_MOVE_REDUCTION = 2;

   /**
    * Default QUIESCENT_MAX_DEPTH.
    * <p>
    * Maximum depth for quiescent search (tactical move analysis).
    * Default: 16 - ply seems like a reasonable value.
    */
   public static int QUIESCENT_MAX_DEPTH = 12 - PLY;

   /**
    * Default MAX_TRANSPOSITION_ENTRIES.
    * <p>
    * Maximum number of entries in each of the transposition tables
    * (white and black). When MAX_TRANSPOSITION_ENTRIES is reached,
    * the eldest entry will be removed (LRU cache behavior).
    */
   public static int MAX_TRANSPOSITION_ENTRIES = 500000;

   /**
    * Default MAX_THEORY_BOOK_ENTRIES.
    * <p>
    * Maximum number of entries in each opening book (white and black).
    * If MAX_THEORY_BOOK_ENTRIES is reached, the eldest entry will be removed.
    */
   public static int MAX_THEORY_BOOK_ENTRIES = 140000;

   /**
    * Default MAX_HISTORY_HEURISTIC_ENTRIES.
    * <p>
    * Maximum number of entries in the history heuristic table.
    * If MAX_HISTORY_HEURISTIC_ENTRIES is reached, the eldest entry will be removed.
    */
   public static int MAX_HISTORY_HEURISTIC_ENTRIES = 500000;

   /**
    * Whether to use partition search for distributed computing.
    */
   public static final boolean PARTITION_SEARCH = false;

   // Private constructor to prevent instantiation
   private EngineConstants() {
      throw new AssertionError("Cannot instantiate constants class");
   }
}
