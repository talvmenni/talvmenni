# WARP.md

This file provides guidance to WARP (warp.dev) when working with code in this repository.

## Project Overview

Talvmenni is a Java-based distributed chess engine originally developed as a B.Sc. project. The engine implements various chess algorithms including alpha-beta search with optimizations like transposition tables, quiescent search, and null-move pruning. It was designed to work with Sun Microsystems Jini/JavaSpaces for distributed computing.

## Project Structure

The repository contains two main Eclipse projects:

- **org.forritan.talvmenni**: Core chess engine implementation
- **org.forritan.talvmenni.worker**: Distributed worker component for parallel search

### Core Package Organization

- `org.forritan.talvmenni.bitboard`: Bitboard representation of chess positions, including piece masks, attack tables, and move generation
- `org.forritan.talvmenni.search`: Search algorithms (AlphaBeta, NegaMax, MTDf, with various optimizations)
- `org.forritan.talvmenni.strategy`: High-level strategy implementations that combine search and evaluation
- `org.forritan.talvmenni.knowledge`: Position representation, move history, transposition tables, opening theory books
- `org.forritan.talvmenni.knowledge.evaluation`: Board evaluation functions
- `org.forritan.talvmenni.ui`: Protocol implementations (XBoard, UCI, Console) for interfacing with chess GUIs
- `src-unittest`: JUnit test suites
- `src-deprecated`: Historical implementations of search algorithms
- `src-misc`: Miscellaneous utilities

## Building and Running

### Prerequisites

- JDK 1.5 or later (original target was Java 1.5)
- JUnit for running tests (path configured via `JUNIT_HOME` variable)
- Required libraries in `org.forritan.talvmenni/lib/`:
  - Jini libraries (jini-core.jar, jini-ext.jar, fiddler.jar)
  - Trove collections (trove.jar)
  - Emory utilities (emory-util.jar)

### Building with Eclipse

The project uses Eclipse as the primary IDE:
1. Import both projects (`org.forritan.talvmenni` and `org.forritan.talvmenni.worker`) into Eclipse
2. Ensure the classpath is configured correctly (see `.classpath` files)
3. Build using Eclipse's Java builder

### Running the Engine

Run the engine JAR with JVM options:
```bash
java -Xms128M -Xmx396M \
  -DquiescentMaxDepth=0 \
  -Dply=5 \
  -Dstrategy=pidabqtt \
  -Djava.security.policy=policy.all \
  -jar org.forritan.talvmenni/talvmenni.jar
```

Key system properties:
- `ply`: Search depth (default: 6)
- `quiescentMaxDepth`: Maximum depth for quiescent search
- `strategy`: Strategy selection (e.g., `pidabqtt` for Parallel Iterative Deepening AlphaBeta with Quiescent and Transposition Table)

### Running Tests

Tests are organized under `src-unittest` using JUnit. Run the main test suite:
- Entry point: `org.forritan.talvmenni.AllTests.suite()`
- Includes: `org.forritan.talvmenni.bitboard.AllTests` and `org.forritan.talvmenni.evaluation.AllTests`

## Architecture Overview

### Search Architecture

The engine uses a **Strategy Pattern** for different search algorithms:
- `Strategy` interface defines `getNextMove(Position, boolean)` 
- Strategies wrap `Search` implementations which perform the actual tree search
- Search algorithms include:
  - Basic: NegaMax, AlphaBeta
  - Optimized: AlphaBeta with transposition tables, quiescent search, null-move pruning
  - Advanced: MTDf (Memory-enhanced Test Driver with node f)
  - Parallel: Multi-threaded variants for distributed search

### Position Representation

Uses **bitboard** representation for efficient board state:
- 64-bit integers represent piece positions
- Separate bitboards for each piece type and color
- Pre-computed attack tables for fast move generation
- `Position` interface provides immutable position states

### Key Components

**ChessEngine**: Main engine class that:
- Wraps a Strategy instance
- Implements Observer pattern for UI updates
- Manages protocol handlers (XBoard, UCI, Console)
- Runs asynchronously using thread pools

**TalvMenni**: Configuration class with constants:
- PLY (default 6)
- QUIESCENT_MAX_DEPTH (default 12 - PLY)
- NULL_MOVE_REDUCTION (2)
- MAX_TRANSPOSITION_ENTRIES (500,000)
- MAX_THEORY_BOOK_ENTRIES (140,000)

**UI Protocols**:
- `XboardProtocol`: Chess Engine Communication Protocol (Winboard/XBoard)
- `UciProtocol`: Universal Chess Interface
- `ConsoleProtocol`: Direct console interaction

### Transposition Tables and Knowledge

- **Transposition tables**: Cache previously evaluated positions to avoid redundant search
- **Opening books**: Theory book with pre-computed opening lines (`openingbook.txt`)
- **History heuristic**: Move ordering optimization based on historical success

## Development Patterns

### Search Implementation Pattern

Search algorithms implement the `Search` interface:
- `getBestMoves(Position, Evaluation, boolean)`: Returns list of best moves
- `setPly(int)`: Configure search depth
- Integrates with `Evaluation` for static position assessment
- Uses `PrincipalVariation` to track best line

### Strategy Implementation Pattern

Strategies implement the `Strategy` interface:
- Wrap a Search instance
- May include opening book consultation
- Handle iterative deepening
- Manage time control and search termination

### Immutability Pattern

Position objects are immutable:
- `ImmutablePosition` ensures thread-safety
- Position changes create new position objects
- Enables safe caching in transposition tables

## Protocol Support

The engine supports standard chess protocols for GUI integration:
- **XBoard/Winboard Protocol**: Traditional chess GUI protocol
- **UCI (Universal Chess Interface)**: Modern standard protocol
- **Console**: Text-based direct interaction

## Historical Context

This is a B.Sc. project from 2004-2006 migrated from SourceForge. The codebase reflects the distributed computing trends of that era with Jini/JavaSpaces integration. While some components are deprecated, the core search and evaluation algorithms remain educational examples of chess programming techniques.
