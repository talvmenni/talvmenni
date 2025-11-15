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

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Observable;
import java.util.Observer;

import org.talvmenni.EngineProtocol;
import org.talvmenni.knowledge.ImmutablePosition;
import org.talvmenni.knowledge.Move;
import org.talvmenni.knowledge.MoveHistory;
import org.talvmenni.knowledge.Position;
import org.talvmenni.knowledge.Position.ColorPosition;
import org.talvmenni.strategy.Strategy;
import org.talvmenni.ui.ConsoleProtocol;
import org.talvmenni.ui.UciProtocol;
import org.talvmenni.ui.UiProtocol;
import org.talvmenni.ui.XboardProtocol;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;


public class ChessEngine extends Observable implements Runnable {

   private Strategy                  strategy;
   private boolean                   running;
   private Protocol                  protocol;
   private ThreadFactory                      threadFactory;
   private LinkedBlockingQueue<String>        inMessages;
   private LinkedBlockingQueue<String>        outMessages;
   private ProtocolHandler           protocolHandler;

   public static ChessEngine create(
         Strategy strategy) {
      return new ChessEngine(
            strategy);
   }

   private ChessEngine(
         Strategy strategy) {
      this.running= false;
      this.protocol= new ProtocolImpl();
      this.strategy= strategy;
      this.threadFactory= TalvMenni.getThreadFactory();
      this.inMessages= new LinkedBlockingQueue<>();
      this.outMessages= new LinkedBlockingQueue<>();
   }

   public synchronized boolean isRunning() {
      return this.running;
   }

   public synchronized void run() {
      this.running= true;
      this.protocolHandler= new ProtocolHandler();
      this.threadFactory.newThread(
            this.protocolHandler).start();
      this.threadFactory.newThread(
            new InStreamHandler()).start();
      this.threadFactory.newThread(
            new OutStreamHandler()).start();
   }

   public synchronized Protocol getProtocol() {
      return this.protocol;
   }

   public synchronized void addObserver(
         Observer observer) {
      this.protocolHandler.addObserver(observer);
      this.protocol.getDebugInfo().addObserver(
            observer);
      this.strategy.getDebugInfo().addObserver(
            observer);
      this.strategy.getSearch().getDebugInfo().addObserver(
            observer);
      this.strategy.getSearch().getThinking().addObserver(
            observer);
   }

   /**
    * Chess Engine Protocol interface.
    * Extends EngineProtocol to provide the full protocol interface.
    */
   public interface Protocol extends EngineProtocol {
      // All methods are already defined in EngineProtocol
      // This interface now returns Strategy instead of Object for type safety
      @Override
      Strategy getStrategy();
      
      // Return the specific DebugInfo type from EngineProtocol
      @Override
      EngineProtocol.DebugInfo getDebugInfo();
   }

   private class ProtocolImpl implements Protocol {

      //      private ObjectCreationStatistics objectCreationStatistics;
      private EngineProtocol.DebugInfo  debugInfo;
      private UiProtocol uiProtocol;
      private Position   currentPosition;
      private boolean    go          = false;
      private boolean    whiteToMove = true;

      public ProtocolImpl() {
         this.debugInfo= new EngineProtocol.DebugInfo();
         //         this.objectCreationStatistics= new ObjectCreationStatistics();
      }

      //      public synchronized ObjectCreationStatistics
      // getObjectCreationStatistics() {
      //         return this.objectCreationStatistics;
      //      }

      public synchronized EngineProtocol.DebugInfo getDebugInfo() {
         return this.debugInfo;
      }

      public synchronized String processInput(
            String theInput) {
         String theOutput= null;
         if (uiProtocol == null) {
            if (theInput.equalsIgnoreCase("xboard")) {
               uiProtocol= XboardProtocol.create(this); //Change protocol to
               // XboardProtocol
            } else if (theInput.equals("uci")) {
               uiProtocol= UciProtocol.create(this); //Change protocol to
               // UCIProtocol
            } else if (theInput.equals("cmd")) {
               uiProtocol= ConsoleProtocol.create(this); //Change protocol to
               // ConsoleProtocol
            }
         }
         if (uiProtocol != null) {
            theOutput= uiProtocol.processInput(theInput);
         }
         return theOutput;
      }

      public synchronized void stop() {
         this.setCurrentPosition(null);
         this.go= false;
         ChessEngine.this.running= false;
         //         try {
         //            // InStreamHandler is blocking on System.in, so we close it, so that
         //            // the InStreamHandler thread gets interrupted.
         //            System.in.close();
         //         } catch (IOException e) {} // just exit quietly...
      }

      public synchronized void newGame() {
         try {
            this.setCurrentPosition(Position.Factory.createInitial(ImmutablePosition.class));
            MoveHistory.getInstance().reset();
            this.getStrategy().getSearch().getHistoryHeuristic().clear();
            this.whiteToMove= true;
            this.go= true;

         } catch (IllegalArgumentException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
         } catch (SecurityException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
         } catch (InstantiationException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
         } catch (IllegalAccessException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
         } catch (InvocationTargetException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
         } catch (NoSuchMethodException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
         }
      }

      public synchronized void whiteToMove() {
         this.whiteToMove= true;
      }

      public synchronized void blackToMove() {
         this.whiteToMove= false;
      }

      public synchronized boolean isWhiteToMove() {
         return this.whiteToMove;
      }

      public synchronized Position getCurrentPosition() {
         return this.currentPosition;
      }

      public synchronized void setCurrentPosition(
            Position position) {
         this.currentPosition= position;
         if (position != null) {
            this.currentPosition= position.getImmutable();
            if (this.whiteToMove) {
               this.debugInfo.postPossibleMoves(this.currentPosition.getWhite()
                     .getPossibleMoves());
            } else {
               this.debugInfo.postPossibleMoves(this.currentPosition.getBlack()
                     .getPossibleMoves());
            }
         }
      }

      //      public synchronized Move makeMove(
      //            long fromSquare,
      //            long toSquare) {
      //         return this.makeMove(
      //               fromSquare,
      //               toSquare,
      //               ChessEngine.this.strategy.getPromotionPiece());
      //      }

      public synchronized void setPositionFromFEN(
            String FENString) {
         ColorPosition tuple= Position.Factory.createPositionFromFEN(
               TalvMenni.PARTITION_SEARCH,
               false,
               FENString);
         if (tuple.whiteToMove.booleanValue()) {
            this.whiteToMove();
         } else {
            this.blackToMove();
         }
         this.setCurrentPosition(tuple.position);
      }

      public synchronized Move makeMove(
            long fromSquare,
            long toSquare,
            int promotionPiece) {
         //         this.objectCreationStatistics
         //               .post("ChessEngine.ProtocolImpl.makeMove(...)");
         //         this.objectCreationStatistics
         //               .post(ObjectCreationStatistics.ResetObjectCreationStats);
         Move move= new Move(
               this.getCurrentPosition(),
               fromSquare,
               toSquare,
               promotionPiece);
         MoveHistory.getInstance().add(
               move);
         this.whiteToMove= !this.whiteToMove;
         this.setCurrentPosition(move.toPosition);
         //         this.objectCreationStatistics
         //               .post(ObjectCreationStatistics.PrintObjectCreationStats);
         return move;
      }

      public synchronized Move makeNextMove() {
         //         this.objectCreationStatistics
         //               .post("ChessEngine.ProtocolImpl.makeNextMove()");
         //         this.objectCreationStatistics
         //               .post(ObjectCreationStatistics.ResetObjectCreationStats);
         Position.Move nextMove= ChessEngine.this.strategy.getNextMove(
               this.getCurrentPosition(),
               this.whiteToMove);
         Move move= null;
         if (nextMove != null) {
            move= new Move(
                  this.getCurrentPosition(),
                  nextMove.from,
                  nextMove.to,
                  nextMove.promotionPiece);
            MoveHistory.getInstance().add(
                  move);
            this.whiteToMove= !this.whiteToMove;
            this.setCurrentPosition(move.toPosition);
         }
         //         this.objectCreationStatistics
         //               .post(ObjectCreationStatistics.PrintObjectCreationStats);
         return move;
      }

      public synchronized boolean isGo() {
         return this.go;
      }

      public synchronized boolean setGo(
            boolean go) {
         return this.go= go;
      }

      public synchronized Strategy getStrategy() {
         return ChessEngine.this.strategy;
      }

      public synchronized void postThinking(
            boolean observeIt) {
         if (observeIt) {
            ChessEngine.this.strategy.getThinking().addObserver(
                  new Observer() {
                     public void update(
                           Observable o,
                           Object arg) {
                        if (arg instanceof String) {
                           this.updateText((String) arg);
                        }
                     }

                     private void updateText(
                           String text) {
                        ChessEngine.this.outMessages.add(text);
                     }
                  });
         } else {
            ChessEngine.this.strategy.getSearch().getThinking()
                  .deleteObservers();
         }
      }

   }

   private class ProtocolHandler extends Observable implements Runnable {
      public void run() {
         while (ChessEngine.this.isRunning()) {
            try {
               String message= (String) ChessEngine.this.inMessages.take();
               this.setChanged();
               this.notifyObservers(message);
               String reply= ChessEngine.this.protocol.processInput(message);
               if (reply != null
                     && reply.length() > 0) {
                  ChessEngine.this.outMessages.add(reply);
                  this.setChanged();
                  this.notifyObservers(reply);
               }
            } catch (InterruptedException e) {
               e.printStackTrace();
            }
         }
      }
   }

   private class InStreamHandler implements Runnable {
      public void run() {
         BufferedReader inReader= new BufferedReader(
               new InputStreamReader(
                     System.in));
         String inputMessage= "";
         while (ChessEngine.this.isRunning()) {
            try {
               inputMessage= inReader.readLine();
            } catch (IOException e) {
               e.printStackTrace();
            }
            if (inputMessage != null) {
               ChessEngine.this.inMessages.add(inputMessage);
            }
            inputMessage= null;
         }
      }
   }

   private class OutStreamHandler implements Runnable {
      public void run() {
         while (ChessEngine.this.isRunning()) {
            try {
               System.out.println(ChessEngine.this.outMessages.take());
            } catch (InterruptedException e) {
               e.printStackTrace();
            }
         }
      }
   }
}
