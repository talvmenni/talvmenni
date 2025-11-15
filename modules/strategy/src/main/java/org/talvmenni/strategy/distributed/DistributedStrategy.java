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

package org.talvmenni.strategy.distributed;

import org.talvmenni.strategy.Strategy;

/**
 * Marker interface for distributed chess engine strategies.
 * <p>
 * This interface extends the base {@link Strategy} interface and serves as
 * a marker for strategies that distribute computation across multiple nodes
 * or workers.
 * <p>
 * <b>Historical Note:</b> The original implementation used Jini/JavaSpaces
 * (circa 2004) for distributed computing. This has been removed in favor of
 * modern alternatives.
 * <p>
 * <b>Future Implementation Options:</b>
 * <ul>
 *   <li><b>Apache Kafka + Streams:</b> For event-driven distributed processing</li>
 *   <li><b>Apache Ignite:</b> For in-memory distributed computing</li>
 *   <li><b>Hazelcast:</b> For distributed data structures and compute</li>
 *   <li><b>Akka:</b> For actor-based distributed systems</li>
 *   <li><b>gRPC:</b> For custom distributed worker pools</li>
 *   <li><b>Spring Cloud:</b> For microservices-based distribution</li>
 * </ul>
 * <p>
 * <b>Design Considerations:</b>
 * Implementations should consider:
 * <ul>
 *   <li>Network latency vs computation time trade-offs</li>
 *   <li>Serialization overhead for position/move data</li>
 *   <li>Work distribution granularity (per-move vs per-branch)</li>
 *   <li>Fault tolerance and worker recovery</li>
 *   <li>Load balancing across heterogeneous workers</li>
 * </ul>
 *
 * @see Strategy
 * @since 2.0.0
 */
public interface DistributedStrategy extends Strategy {
    
    /**
     * Returns the number of distributed workers available for computation.
     * <p>
     * This can be used for:
     * <ul>
     *   <li>Work distribution decisions</li>
     *   <li>Monitoring and metrics</li>
     *   <li>Dynamic strategy adjustment</li>
     * </ul>
     *
     * @return the number of active workers, or 0 if distribution is not active
     */
    default int getWorkerCount() {
        return 0;
    }
    
    /**
     * Indicates whether the distributed strategy is currently active and
     * able to distribute work.
     *
     * @return true if distribution is active, false otherwise
     */
    default boolean isDistributionActive() {
        return getWorkerCount() > 0;
    }
}
