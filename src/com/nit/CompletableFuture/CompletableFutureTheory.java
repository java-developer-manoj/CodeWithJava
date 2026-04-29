package com.nit.CompletableFuture;

public class CompletableFutureTheory {


        /**
         * CompletableFuture is a class available in the java.util.concurrent package.
         *
         * It is used for ASYNCHRONOUS and NON-BLOCKING programming in Java.
         *
         * Introduced in Java 8.
         *
         * CompletableFuture implements:
         *   - Future interface
         *   - CompletionStage interface
         *
         * Unlike Future, CompletableFuture allows:
         *   - Task chaining
         *   - Combining multiple async tasks
         *   - Proper exception handling
         *   - Non-blocking execution
         *
         * By default, tasks run in:
         *   ForkJoinPool.commonPool()
         *
         * Two main factory methods:
         *
         *   1) runAsync()
         *        - Executes task asynchronously
         *        - Does NOT return result
         *
         *   2) supplyAsync()
         *        - Executes task asynchronously
         *        - Returns result
         *
         * Important Methods:
         *
         *   thenApply()      → Transform result
         *   thenAccept()     → Consume result (no return)
         *   thenRun()        → Run another task
         *   thenCompose()    → Chain dependent async tasks
         *   thenCombine()    → Combine independent tasks
         *   exceptionally()  → Handle exceptions
         *   handle()         → Handle success + failure
         *   allOf()          → Wait for all futures
         *   anyOf()          → Return first completed future
         *
         * get() vs join():
         *
         *   get()   → throws checked exceptions
         *   join()  → throws unchecked exceptions
         *
         * Best Practice:
         *   - Use custom Executor for production systems
         *   - Avoid blocking using get() unnecessarily
         *
         * Comparable vs CompletableFuture:
         *
         *   Comparable  → Defines natural ordering
         *   Comparator  → Defines custom ordering
         *   CompletableFuture → Defines async workflow pipeline
         *
         * Real World Usage:
         *   - Calling multiple REST APIs in parallel
         *   - DB + External service combination
         *   - Microservices communication
         *   - Performance optimization
         */


}
