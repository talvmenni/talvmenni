# Phase 2: Local Strategies & Console - IN PROGRESS

## What Was Done

### Successfully Completed ✅
1. **Created Phase 2 Branch** - `modernization/phase-2`
2. **Copied All Source Files** to new module structure:
   - ✅ Bitboard package → `modules/engine-core/`
   - ✅ Knowledge package → `modules/engine-core/`
   - ✅ Search package → `modules/engine-core/`
   - ✅ Strategy package → `modules/strategy/`
   - ✅ UI (Protocol) package → `modules/protocol/`
   - ✅ Core engine files (`ChessEngine`, `TalvMenni`)

### Current Issue ⚠️

**Character Encoding Problem:**
- All Java files have Icelandic characters (Eyðun) in copyright headers
- Original files use ISO-8859-1 or similar encoding
- Maven compiler expects UTF-8
- Error: "unmappable character (0xF0) for encoding UTF-8"

**Files Affected:** ~93 Java files across all modules

## Solution Required

### Option 1: Fix Encoding with iconv (Recommended)
```bash
# Convert all Java files from ISO-8859-1 to UTF-8
find modules -name "*.java" -exec sh -c '
  iconv -f ISO-8859-1 -t UTF-8 "$1" > "$1.tmp" && mv "$1.tmp" "$1"
' _ {} \;

# Clean up any sed artifacts
find modules -name ".!*" -delete
```

### Option 2: Simplify Copyright Headers
Replace problematic copyright headers with ASCII-only version:
```java
/**
 * talvmenni - A distributed chess-engine implemented in Java(TM)
 * and against Sun Microsystems Jini/JavaSpaces(TM).
 *  
 * Copyright (C) 2004-2006 Eydhun Lamhauge and Eydhun Nielsen
 * 
 * Licensed under the Apache License, Version 2.0...
 */
```

### Option 3: Change Maven Encoding
Add to parent POM (less ideal):
```xml
<properties>
    <project.build.sourceEncoding>ISO-8859-1</project.build.sourceEncoding>
</properties>
```

## Next Steps (After Encoding Fix)

### 1. Fix Compilation Errors
Once encoding is resolved, expect additional compilation issues:
- Missing Jini/JavaSpaces imports (need to be removed/replaced)
- Trove collections need replacement
- Observer/Observable deprecation warnings
- Thread factory modernization

### 2. Remove Jini Dependencies
Files using Jini/JavaSpaces:
- `AbstractParallelStrategy.java` - Heavy Jini usage
- `SimpleOneLevelAlphaBetaParallelStrategy.java`
- `ParallelIterativDeepeningAlphaBeta*.java`

**Strategy:** Comment out distributed strategies for now, focus on local strategies.

### 3. Replace Trove Collections
Trove is used in:
- `Transposition.java` - THashMap
- `HistoryHeuristic.java` - TLongIntHashMap
- `TheoryBook.java` - TLongObjectHashMap

**Replacement:**
```java
// OLD: gnu.trove.THashMap
import org.eclipse.collections.api.map.MutableMap;
import org.eclipse.collections.impl.map.mutable.UnifiedMap;

// OLD: gnu.trove.TLongIntHashMap  
import org.eclipse.collections.api.map.primitive.MutableLongIntMap;
import org.eclipse.collections.impl.map.primitive.LongIntHashMap;

// OLD: gnu.trove.TLongObjectHashMap
import org.eclipse.collections.api.map.primitive.MutableLongObjectMap;
import org.eclipse.collections.impl.map.primitive.LongObjectHashMap;
```

### 4. Modernize Concurrency
Replace `edu.emory.mathcs.util.concurrent` with `java.util.concurrent`:
```java
// OLD
import edu.emory.mathcs.util.concurrent.PlainThreadFactory;
import edu.emory.mathcs.util.concurrent.ThreadFactory;

// NEW  
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
// Or use Virtual Threads:
Thread.startVirtualThread(() -> { ... });
```

### 5. Port Local Strategies First
Focus on non-distributed strategies:
- ✅ `AlphaBetaStrategy`
- ✅ `NegaMaxStrategy`
- ✅ `IterativeDeepeningAlphaBetaStrategy`
- ✅ `IterativeDeepeningAlphaBetaWithQuiescentAndTranspositionTableStrategy`
- ✅ `MTDfStrategyWithTranspositionTable`

Skip distributed strategies (Phase 4):
- ❌ `AbstractParallelStrategy`
- ❌ `ParallelIterativDeepeningAlphaBetaWithTranspositionTableStrategy`
- ❌ `ParallelIterativDeepeningAlphaBetaWithQuiescentAndTranspositionTableStrategy`
- ❌ `SimpleOneLevelAlphaBetaParallelStrategy`

### 6. Port Unit Tests
Convert JUnit 3/4 to JUnit 5:
```java
// OLD JUnit 3/4
import junit.framework.Test;
import junit.framework.TestCase;
public class FooTest extends TestCase {
    public void testBar() { ... }
}

// NEW JUnit 5
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class FooTest {
    @Test
    void shouldBar() { ... }
}
```

### 7. Create Configuration Properties
```java
@ConfigurationProperties(prefix = "talvmenni.engine")
public class EngineProperties {
    private int ply = 6;
    private int quiescentMaxDepth = 6;
    private int nullMoveReduction = 2;
    private int maxTranspositionEntries = 500000;
    private int maxTheoryBookEntries = 140000;
    private int maxHistoryHeuristicEntries = 500000;
    // ... getters/setters
}
```

## Estimated Remaining Work

| Task | Effort | Priority |
|------|--------|----------|
| Fix encoding | 30 min | HIGH |
| Remove Jini imports | 1 hour | HIGH |
| Replace Trove collections | 2 hours | HIGH |
| Modernize concurrency | 1 hour | MEDIUM |
| Fix compilation errors | 2 hours | HIGH |
| Port unit tests | 3 hours | MEDIUM |
| Create config properties | 1 hour | LOW |
| Test local strategies | 2 hours | HIGH |
| Wire UCI/XBoard protocols | 2 hours | MEDIUM |

**Total Remaining:** ~15 hours (2 days)

## Commands to Resume

```bash
# Switch to phase 2 branch
git checkout modernization/phase-2

# Fix encoding (choose one approach above)
find modules -name "*.java" -exec sh -c '
  iconv -f ISO-8859-1 -t UTF-8 "$1" > "$1.tmp" && mv "$1.tmp" "$1"
' _ {} \;

# Clean up sed artifacts
find modules -name ".!*" -delete

# Try compile
mvn clean compile

# Fix remaining issues iteratively
mvn clean compile 2>&1 | head -50
```

## File Statistics

- **Total Java files copied:** 93
- **Files in engine-core:** ~72
- **Files in strategy:** ~15
- **Files in protocol:** ~6
- **Files with encoding issues:** ~93 (all files)

## Architecture Notes

### Module Dependencies (After Fix)
```
protocol (UI)
  └── strategy
        └── engine-core
              ├── bitboard (no external deps)
              ├── knowledge (uses Eclipse Collections)
              ├── search (uses knowledge, bitboard)
              └── evaluation (uses bitboard)
```

### Key Classes to Modernize

**High Priority:**
1. `TalvMenni.java` - Configuration constants
2. `ChessEngine.java` - Main engine orchestration
3. `Position.java` - Core position interface
4. `Search.java` - Search algorithm interface
5. `Strategy.java` - Strategy pattern interface

**Medium Priority:**
6. `Transposition.java` - Needs Caffeine integration
7. `TheoryBook.java` - Opening book
8. `HistoryHeuristic.java` - Move ordering

## Success Criteria (Phase 2)

- [ ] All modules compile without errors
- [ ] Local strategies work (non-distributed)
- [ ] At least one unit test passes
- [ ] Can create Position and execute basic search
- [ ] No Jini dependencies in local code
- [ ] Eclipse Collections integrated
- [ ] Configuration properties working

## When Phase 2 is Complete

Phase 2 will be complete when:
1. ✅ `mvn clean install` succeeds
2. ✅ At least one local strategy compiles and runs
3. ✅ Can execute a simple alpha-beta search
4. ✅ Basic position evaluation works
5. ✅ Core unit tests pass

Then proceed to Phase 3 (Kafka Infrastructure) or continue with Phase 2b (UCI/XBoard protocols).

---

**Status:** 🟡 IN PROGRESS (Blocked by encoding issues)  
**Blocked By:** Character encoding conversion needed  
**Next Action:** Fix ISO-8859-1 → UTF-8 encoding for all Java files
