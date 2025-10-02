# Talvmenni Modernization Plan

## Executive Summary

This document outlines the strategy for modernizing the 20-year-old Talvmenni chess engine from a Jini/JavaSpaces-based distributed system to a modern Spring Boot + Modulith + Kafka architecture with containerization support.

## Current State Analysis

### Architecture Overview

**Current Technology Stack:**
- Java 1.5 (JDK 5)
- Jini/JavaSpaces for distributed computing and tuple space coordination
- Eclipse-based project structure
- Direct JAR execution with system properties
- Manual threading with Emory Concurrent Utils
- No dependency management (manual lib/ directory)

**Distributed Components:**
- **Master-Worker Pattern**: Uses JavaSpaces as a coordination mechanism
  - `AbstractParallelStrategy` - Master node that distributes search tasks
  - `GenericWorker` - Worker nodes that consume tasks from JavaSpace
  - `Task/Result` entries written to/read from JavaSpace (tuple space)
  - Lease-based lifecycle management
  
**JavaSpace Usage:**
1. **Task Distribution**: Master writes `Task` entries to JavaSpace
2. **Worker Coordination**: Workers read tasks, process them, write results
3. **Result Collection**: Master takes `Result` entries from JavaSpace
4. **Worker Registration**: Workers register themselves in the space
5. **Distributed Semaphores**: Coordination primitives using space entries

**Key Parallel Strategies:**
- `ParallelIterativDeepeningAlphaBetaWithQuiescentAndTranspositionTableStrategy`
- `ParallelIterativDeepeningAlphaBetaWithTranspositionTableStrategy`
- `SimpleOneLevelAlphaBetaParallelStrategy`

## Target Architecture

### Technology Stack

**Core Framework:**
- **Spring Boot 3.x** - Modern application framework
- **Spring Modulith** - Modular monolith architecture with event-driven communication
- **Java 21** - Latest LTS with virtual threads, records, pattern matching
- **Maven/Gradle** - Modern dependency management

**Messaging & Distribution:**
- **Apache Kafka** - Event streaming platform replacing JavaSpaces
  - Topic-based task distribution
  - Consumer groups for worker coordination
  - Event sourcing for game history
  
**Containerization:**
- **Docker** - Container images for engine and workers
- **Docker Compose** - Local development orchestration
- **Kubernetes** (optional) - Production deployment

**Console Interface:**
- **Spring Shell** - Interactive CLI for chess protocols
- **Picocli** (alternative) - Command-line interface framework

**Observability:**
- **Spring Boot Actuator** - Health checks and metrics
- **Micrometer** - Metrics collection
- **Structured logging** with SLF4J/Logback

### Modulith Structure

```
talvmenni/
├── talvmenni-app/                    # Spring Boot application
│   ├── src/main/java/
│   │   └── org/forritan/talvmenni/
│   │       ├── TalvmenniApplication.java
│   │       └── config/
│   └── src/main/resources/
│       ├── application.yml
│       └── openingbook.txt
│
├── modules/
│   ├── engine-core/                  # Core chess engine (bounded context)
│   │   ├── bitboard/                 # Bitboard representation
│   │   ├── search/                   # Search algorithms
│   │   ├── evaluation/               # Position evaluation
│   │   └── knowledge/                # Position, moves, transposition
│   │
│   ├── strategy/                     # Strategy implementations (bounded context)
│   │   ├── local/                    # Single-threaded strategies
│   │   ├── parallel/                 # Multi-threaded strategies
│   │   └── distributed/              # Kafka-based distributed strategies
│   │
│   ├── protocol/                     # Chess protocols (bounded context)
│   │   ├── xboard/                   # XBoard/Winboard protocol
│   │   ├── uci/                      # UCI protocol
│   │   └── console/                  # Console protocol
│   │
│   ├── distribution/                 # Distributed computing (bounded context)
│   │   ├── coordinator/              # Task coordinator (Master)
│   │   ├── worker/                   # Worker implementations
│   │   ├── events/                   # Domain events
│   │   └── kafka/                    # Kafka integration
│   │
│   └── theory/                       # Opening book and endgame tables
│
└── docker/
    ├── Dockerfile.engine
    ├── Dockerfile.worker
    └── docker-compose.yml
```

### Module Boundaries & Events

**Module Events (Spring Modulith):**

```java
// distribution module publishes
@DomainEvent
public record SearchTaskCreated(
    String taskId,
    Position position,
    int depth,
    int alpha,
    int beta,
    Instant createdAt
) {}

@DomainEvent
public record SearchTaskCompleted(
    String taskId,
    List<Move> bestMoves,
    int evaluation,
    Instant completedAt
) {}

// engine-core module publishes
@DomainEvent
public record MoveCalculated(
    Move move,
    int evaluation,
    PrincipalVariation pv
) {}

@DomainEvent
public record PositionEvaluated(
    Position position,
    int score
) {}
```

## Migration Strategy

### Phase 1: Foundation & Core Modernization (Weeks 1-3)

**Objectives:**
- Set up modern build system
- Modernize core chess engine (non-distributed parts)
- No functionality changes, just infrastructure

**Tasks:**
1. **Build System Setup**
   - Create Maven/Gradle multi-module project
   - Migrate from Java 1.5 to Java 21
   - Replace manual lib/ dependencies with Maven Central artifacts
   - Replace Jini dependencies with modern equivalents (placeholders)
   - Replace Trove with Java Collections or Eclipse Collections
   - Replace Emory Utils with java.util.concurrent

2. **Core Engine Modernization**
   - Extract `engine-core` module (bitboard, search, evaluation, knowledge)
   - Keep all bitboard logic intact (it's solid)
   - Convert to records where appropriate (Position, Move, etc.)
   - Modernize collections and concurrency primitives
   - Add JUnit 5 for tests

3. **Spring Boot Setup**
   - Create `talvmenni-app` with Spring Boot 3.x
   - Add Spring Modulith dependency
   - Set up basic application structure
   - Configure logging and actuator

**Deliverables:**
- Working build with Maven/Gradle
- Core engine compiles and tests pass
- Spring Boot application starts (no functionality yet)

### Phase 2: Local Strategies & Console (Weeks 4-5)

**Objectives:**
- Implement non-distributed strategies
- Add Spring Shell console interface
- Support UCI/XBoard protocols

**Tasks:**
1. **Strategy Module**
   - Extract `strategy` module
   - Implement local (single-threaded) strategies first
   - Implement parallel (multi-threaded) strategies using Virtual Threads
   - Use ExecutorService with Virtual Threads for parallel search

2. **Protocol Module**
   - Extract `protocol` module
   - Modernize XBoard protocol handler
   - Modernize UCI protocol handler
   - Create Spring Shell-based console

3. **Integration**
   - Wire modules together with Spring
   - Test with chess GUIs (Arena, Winboard, Cute Chess)
   - Performance baseline testing

**Deliverables:**
- Working chess engine with local strategies
- UCI/XBoard protocols functional
- Console interface working
- Can play games via chess GUIs

### Phase 3: Kafka Infrastructure (Week 6)

**Objectives:**
- Set up Kafka for distributed coordination
- Replace JavaSpaces concepts with Kafka topics

**Tasks:**
1. **Kafka Setup**
   - Add Kafka to Docker Compose
   - Create topic structure:
     ```
     talvmenni.tasks.search         # Search task distribution
     talvmenni.results.search       # Search results
     talvmenni.workers.heartbeat    # Worker health
     talvmenni.workers.registration # Worker registration
     ```

2. **Kafka Integration**
   - Add Spring Kafka dependencies
   - Create producer/consumer configurations
   - Implement serialization for chess objects (Avro or JSON)
   - Add health checks for Kafka connectivity

**Deliverables:**
- Kafka running in Docker Compose
- Topic structure defined
- Basic producer/consumer working

### Phase 4: Distributed Strategies (Weeks 7-8)

**Objectives:**
- Implement Kafka-based distributed search
- Replace JavaSpaces master-worker pattern

**Tasks:**
1. **Distribution Module**
   - Create `distribution` module
   - Implement `SearchCoordinator` (Master replacement)
     - Publishes `SearchTaskCreated` events to Kafka
     - Consumes `SearchTaskCompleted` events from Kafka
     - Aggregates results
   
2. **Worker Implementation**
   - Create separate Spring Boot worker application
   - Consumes tasks from Kafka
   - Executes search locally
   - Publishes results back to Kafka
   - Implements health checks

3. **Distributed Strategies**
   - Port `ParallelIterativDeepeningAlphaBetaWithQuiescentAndTranspositionTableStrategy`
   - Implement Kafka-based task distribution
   - Handle worker failures and timeouts
   - Implement result aggregation logic

4. **Spring Modulith Integration**
   - Use @ApplicationModuleListener for event handling
   - Module boundaries enforced by Modulith
   - Document module dependencies

**Deliverables:**
- Working distributed search via Kafka
- Multiple workers can process tasks
- Fault tolerance for worker failures
- Performance comparable to original system

### Phase 5: Containerization (Week 9)

**Objectives:**
- Package as Docker containers
- Support horizontal scaling

**Tasks:**
1. **Docker Images**
   ```dockerfile
   # Dockerfile.engine
   FROM eclipse-temurin:21-jre-alpine
   COPY target/talvmenni-app.jar /app/talvmenni.jar
   EXPOSE 8080
   CMD ["java", "-jar", "/app/talvmenni.jar"]
   
   # Dockerfile.worker
   FROM eclipse-temurin:21-jre-alpine
   COPY target/talvmenni-worker.jar /app/worker.jar
   CMD ["java", "-jar", "/app/worker.jar"]
   ```

2. **Docker Compose**
   ```yaml
   version: '3.8'
   services:
     zookeeper:
       image: confluentinc/cp-zookeeper:latest
       
     kafka:
       image: confluentinc/cp-kafka:latest
       depends_on:
         - zookeeper
       
     talvmenni-engine:
       build:
         context: .
         dockerfile: docker/Dockerfile.engine
       depends_on:
         - kafka
       ports:
         - "8080:8080"
       
     talvmenni-worker:
       build:
         context: .
         dockerfile: docker/Dockerfile.worker
       depends_on:
         - kafka
       deploy:
         replicas: 3  # Scale workers
   ```

3. **Testing & Scaling**
   - Test with 1, 2, 4, 8 workers
   - Measure performance vs original
   - Document scaling characteristics

**Deliverables:**
- Docker images for engine and workers
- Docker Compose for full stack
- Scaling tests and documentation

### Phase 6: Observability & Production Readiness (Week 10)

**Objectives:**
- Add monitoring and observability
- Performance tuning
- Documentation

**Tasks:**
1. **Metrics & Monitoring**
   - Add Micrometer metrics
   - Track search depth, nodes/second, cache hit rates
   - Monitor Kafka lag
   - Worker health metrics

2. **Performance Optimization**
   - Profile with modern tools (JFR, async-profiler)
   - Optimize with Java 21 features
   - Tune Kafka consumer/producer settings
   - Optimize transposition table for concurrent access

3. **Documentation**
   - Update README with new architecture
   - Docker deployment guide
   - Kubernetes manifests (optional)
   - Performance tuning guide

**Deliverables:**
- Production-ready deployment
- Comprehensive monitoring
- Complete documentation

## Technical Decisions

### JavaSpaces → Kafka Mapping

| JavaSpaces Concept | Kafka Equivalent | Notes |
|-------------------|------------------|-------|
| write(Entry) | producer.send(topic, message) | Fire and forget or async with callback |
| take(Template) | consumer.poll() with commit | Blocking consumption, auto-commit off |
| read(Template) | consumer.peek() or compact topic | Read without removal |
| Lease management | Message TTL + consumer groups | Time-based expiry |
| Transaction | Kafka transactions | Exactly-once semantics |
| Notify | Consumer rebalance listener | React to new messages |

### Key Design Patterns

1. **Event-Driven Architecture**: Modules communicate via domain events
2. **CQRS Light**: Separate task submission from result retrieval
3. **Saga Pattern**: Coordinate distributed search across workers
4. **Outbox Pattern**: Ensure reliable event publishing
5. **Circuit Breaker**: Handle worker failures gracefully

### Technology Choices Rationale

**Why Spring Modulith over Microservices?**
- Start as modular monolith
- Clear module boundaries
- Easy to extract to microservices later
- Lower operational complexity
- Better performance for local strategies

**Why Kafka over alternatives?**
- Industry standard for event streaming
- Built-in durability and replay
- Scales horizontally
- Strong ecosystem
- Good fit for task distribution pattern

**Why Java 21?**
- Virtual threads perfect for chess search (many parallel paths)
- Records reduce boilerplate for data classes
- Pattern matching improves code clarity
- Long-term support (LTS)
- Modern language features

**Why Spring Shell?**
- Native Spring Boot integration
- Easy to implement chess protocols
- Good testing support
- Can add REPL features

## Migration Risks & Mitigations

| Risk | Impact | Mitigation |
|------|--------|------------|
| Performance degradation | High | Benchmark each phase, keep original for comparison |
| Kafka adds latency | Medium | Use async processing, tune Kafka settings, local fallback |
| Virtual threads immaturity | Low | Test thoroughly, fallback to platform threads |
| Loss of tuple space semantics | Medium | Implement similar patterns with Kafka + Redis if needed |
| Complexity increase | Medium | Start simple, add features incrementally |
| Breaking existing integrations | High | Maintain UCI/XBoard protocols unchanged |

## Testing Strategy

1. **Unit Tests**: Migrate existing JUnit tests to JUnit 5
2. **Integration Tests**: Spring Boot test slices for each module
3. **Performance Tests**: Compare with original engine
   - Nodes per second
   - Search depth achieved
   - Scaling efficiency
4. **Protocol Tests**: Automated tests with chess GUIs
5. **Chaos Engineering**: Kill workers randomly, verify resilience

## Success Criteria

- [ ] All existing unit tests pass
- [ ] UCI/XBoard protocols work with standard chess GUIs
- [ ] Performance within 90% of original with same hardware
- [ ] Can scale to 8+ workers efficiently
- [ ] Sub-second startup time with Spring Boot
- [ ] Clean module boundaries verified by Modulith
- [ ] Docker deployment working
- [ ] Comprehensive documentation

## Future Enhancements

1. **Neural Network Evaluation**: Add NNUE (Efficiently Updatable Neural Network)
2. **Cloud Deployment**: Kubernetes manifests for AWS/GCP/Azure
3. **REST API**: HTTP API for web clients
4. **WebSocket Support**: Real-time game streaming
5. **Opening Book Management**: Dynamic book updates via Kafka
6. **ELO Rating System**: Track engine strength
7. **Tournament Mode**: Automated match play
8. **Analysis Mode**: Deep position analysis
9. **Distributed Endgame Tablebase**: Syzygy tablebases on Kafka

## Timeline Summary

| Phase | Duration | Key Deliverable |
|-------|----------|----------------|
| 1. Foundation | 3 weeks | Modern build, Spring Boot app |
| 2. Local Strategies | 2 weeks | Working chess engine |
| 3. Kafka Infrastructure | 1 week | Kafka integration |
| 4. Distributed Strategies | 2 weeks | Distributed search |
| 5. Containerization | 1 week | Docker deployment |
| 6. Production Ready | 1 week | Monitoring & docs |
| **Total** | **10 weeks** | Production-ready modernized engine |

## Getting Started

To begin the modernization:

```bash
# Create new branch
git checkout -b modernization/phase-1

# Create Maven project structure
mvn archetype:generate \
  -DgroupId=org.forritan.talvmenni \
  -DartifactId=talvmenni-parent \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DinteractiveMode=false

# Or use Spring Initializr for Spring Boot setup
curl https://start.spring.io/starter.zip \
  -d dependencies=web,actuator,kafka,modulith \
  -d bootVersion=3.2.0 \
  -d javaVersion=21 \
  -d type=maven-project \
  -d groupId=org.forritan.talvmenni \
  -d artifactId=talvmenni-app \
  -o talvmenni-boot.zip
```

## Questions to Resolve

1. **Keep original project structure during migration?** 
   - Recommendation: Create new structure, reference old code, merge when stable

2. **Gradle vs Maven?**
   - Recommendation: Gradle for better multi-module support and modern features

3. **Redis for shared state?**
   - Recommendation: Start without, add only if needed for transposition tables

4. **Kubernetes or just Docker Compose?**
   - Recommendation: Start with Docker Compose, add K8s manifests as stretch goal

5. **Spring AI integration?**
   - Recommendation: Post-modernization enhancement

## References

- [Spring Modulith Documentation](https://spring.io/projects/spring-modulith)
- [Spring Kafka Documentation](https://spring.io/projects/spring-kafka)
- [Virtual Threads (JEP 444)](https://openjdk.org/jeps/444)
- [Chess Programming Wiki](https://www.chessprogramming.org/)
- [UCI Protocol](http://wbec-ridderkerk.nl/html/UCIProtocol.html)
- [XBoard Protocol](https://www.gnu.org/software/xboard/engine-intf.html)
