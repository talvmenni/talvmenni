/**
 * talvmenni - A distributed chess-engine implemented in Java(TM)
 * and against Sun Microsystems Jini/JavaSpaces(TM).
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

import org.talvmenni.knowledge.Move;
import org.talvmenni.knowledge.Position;

import java.util.Observable;

/**
 * Protocol interface for chess engine communication.
 * <p>
 * This interface defines the contract between the chess engine and
 * external interfaces (UCI, XBoard, Console, etc.). It handles:
 * <ul>
 *   <li>Input processing from external protocols</li>
 *   <li>Game state management</li>
 *   <li>Move execution and generation</li>
 *   <li>Position setup (including FEN strings)</li>
 * </ul>
 *
 * @see org.talvmenni.ui.UiProtocol
 * @since 1.0.0
 */
public interface EngineProtocol {
    
    /**
     * Processes input from an external chess protocol.
     *
     * @param input the input string to process
     * @return the response string, or null if no response is needed
     */
    String processInput(String input);
    
    /**
     * Returns whether the engine is in "go" mode (actively playing).
     *
     * @return true if the engine should make moves, false otherwise
     */
    boolean isGo();
    
    /**
     * Sets the engine's "go" mode.
     *
     * @param go true to enable the engine to make moves
     * @return the new go state
     */
    boolean setGo(boolean go);
    
    /**
     * Starts a new game, resetting the board to the initial position.
     */
    void newGame();
    
    /**
     * Stops the engine and terminates the current game.
     */
    void stop();
    
    /**
     * Enables or disables thinking output (search progress information).
     *
     * @param observeIt true to enable thinking output, false to disable
     */
    void postThinking(boolean observeIt);
    
    /**
     * Sets the engine to expect white's move next.
     */
    void whiteToMove();
    
    /**
     * Sets the engine to expect black's move next.
     */
    void blackToMove();
    
    /**
     * Returns whether it is currently white's turn to move.
     *
     * @return true if white to move, false if black to move
     */
    boolean isWhiteToMove();
    
    /**
     * Returns the current position.
     *
     * @return the current chess position
     */
    Position getCurrentPosition();
    
    /**
     * Sets the current position.
     *
     * @param position the new chess position
     */
    void setCurrentPosition(Position position);
    
    /**
     * Sets the position from a FEN (Forsyth-Edwards Notation) string.
     *
     * @param fenString the FEN string representing the position
     */
    void setPositionFromFEN(String fenString);
    
    /**
     * Makes a move on the current position.
     *
     * @param fromSquare the starting square (bitboard representation)
     * @param toSquare the ending square (bitboard representation)
     * @param promotionPiece the piece to promote to (if pawn promotion)
     * @return the move that was made, or null if the move was invalid
     */
    Move makeMove(long fromSquare, long toSquare, int promotionPiece);
    
    /**
     * Requests the engine to calculate and make the next move.
     *
     * @return the move the engine chose, or null if no legal moves
     */
    Move makeNextMove();
    
    /**
     * Returns the strategy being used by the engine.
     * <p>
     * Note: Returns Object to avoid circular module dependencies.
     * Cast to org.talvmenni.strategy.Strategy in calling code.
     *
     * @return the current strategy
     */
    Object getStrategy();
    
    /**
     * Returns the debug information object for observing engine internals.
     *
     * @return the debug info observable
     */
    DebugInfo getDebugInfo();
    
    /**
     * Debug information observable for engine diagnostics.
     * <p>
     * This class allows observers to receive debug output and
     * diagnostic information from the chess engine.
     */
    class DebugInfo extends Observable {
        
        /**
         * Posts a text message to all observers.
         *
         * @param text the debug text to post
         */
        public synchronized void postText(String text) {
            this.setChanged();
            this.notifyObservers(text);
        }
        
        /**
         * Posts possible moves to all observers for debugging.
         *
         * @param possibleMoves the list of possible moves to post
         */
        public synchronized void postPossibleMoves(java.util.List<?> possibleMoves) {
            this.setChanged();
            this.notifyObservers(possibleMoves);
        }
    }
}
