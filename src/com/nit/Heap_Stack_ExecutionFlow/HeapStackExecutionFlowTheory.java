package com.nit.Heap_Stack_ExecutionFlow;

public class HeapStackExecutionFlowTheory {

    /**
     * /*
     * ================================================================================
     *                     JAVA PROGRAM EXECUTION – COMPLETE THEORY NOTES
     * ================================================================================
     *
     * 1) OVERVIEW
     * -----------
     * Java program execution happens in the following major phases:
     *
     * 1. Compilation Phase
     * 2. Class Loading Phase
     * 3. Linking Phase
     * 4. Initialization Phase
     * 5. Runtime Execution Phase
     * 6. Garbage Collection Phase
     * 7. JVM Shutdown Phase
     *
     * ================================================================================
     * 2) COMPILATION PHASE (Outside JVM)
     * --------------------------------------------------------------------------------
     *
     * Step 1: Write Java Source Code (.java file)
     *
     * Step 2: Compile using javac
     *          javac Demo.java
     *
     * Step 3: Compiler generates Bytecode (.class file)
     *
     * Important Points:
     * - Bytecode is platform independent.
     * - Bytecode contains:
     *     - Method bytecode instructions
     *     - Runtime constant pool
     *     - Class metadata
     *
     * ================================================================================
     * 3) JVM ARCHITECTURE (High Level)
     * --------------------------------------------------------------------------------
     *
     * JVM consists of 3 major subsystems:
     *
     * 1. Class Loader Subsystem
     * 2. Runtime Data Areas (Memory)
     * 3. Execution Engine
     *
     * ================================================================================
     * 4) CLASS LOADER SUBSYSTEM
     * --------------------------------------------------------------------------------
     *
     * Responsible for loading .class files into memory.
     *
     * There are 3 built-in class loaders:
     *
     * 1. Bootstrap ClassLoader
     *    - Loads core Java classes (java.lang.*, etc.)
     *
     * 2. Extension ClassLoader
     *    - Loads extension libraries
     *
     * 3. Application ClassLoader
     *    - Loads user-defined classes
     *
     * Class Loading happens in 3 main phases:
     *
     * ---------------------------------------
     * A) Loading
     * ---------------------------------------
     * - Finds .class file
     * - Loads bytecode into memory
     * - Creates Class object in heap
     *
     * ---------------------------------------
     * B) Linking
     * ---------------------------------------
     * 1. Verification
     *    - Bytecode verification
     *    - Type safety checks
     *    - Security checks
     *
     * 2. Preparation
     *    - Memory allocated for static variables
     *    - Default values assigned (0, null, false)
     *
     * 3. Resolution
     *    - Symbolic references converted to direct references
     *
     * ---------------------------------------
     * C) Initialization
     * ---------------------------------------
     * - Static variables assigned actual values
     * - Static blocks executed
     *
     * ================================================================================
     * 5) JVM MEMORY STRUCTURE (RUNTIME DATA AREAS)
     * --------------------------------------------------------------------------------
     *
     * JVM Memory is divided into:
     *
     * 1. Method Area (Metaspace)
     * 2. Heap Memory
     * 3. Stack Memory
     * 4. PC Register
     * 5. Native Method Stack
     *
     * ================================================================================
     * 6) METHOD AREA (METASPACE)
     * --------------------------------------------------------------------------------
     *
     * Stores:
     * - Class metadata
     * - Static variables
     * - Runtime constant pool
     * - Method bytecode
     * - Static methods
     *
     * Characteristics:
     * - Shared across all threads
     * - Created when JVM starts
     * - Removed when JVM shuts down
     *
     * ================================================================================
     * 7) HEAP MEMORY
     * --------------------------------------------------------------------------------
     *
     * Purpose:
     * - Stores objects
     * - Stores instance variables
     * - Stores arrays
     *
     * Characteristics:
     * - Shared across all threads
     * - Managed by Garbage Collector
     * - Largest memory area
     *
     * Heap is divided into:
     *
     * 1. Young Generation
     *    - Eden Space
     *    - Survivor S0
     *    - Survivor S1
     *
     * 2. Old Generation (Tenured)
     *
     * Object Allocation Flow:
     * - New objects created in Eden
     * - Surviving objects move to Survivor
     * - Long-living objects move to Old Generation
     *
     * ================================================================================
     * 8) OBJECT CREATION FLOW (INTERNAL STEPS)
     * --------------------------------------------------------------------------------
     *
     * When "new" keyword is executed:
     *
     * 1. JVM checks if class is loaded.
     * 2. Memory allocated in Eden space.
     * 3. Memory initialized to default values.
     * 4. Object header created:
     *       - Mark Word (GC + lock info)
     *       - Class metadata pointer
     * 5. Constructor executed.
     * 6. Reference variable stored in stack.
     *
     * Important:
     * - Objects are ALWAYS created in Heap.
     * - Reference variables are stored in Stack.
     *
     * ================================================================================
     * 9) STACK MEMORY
     * --------------------------------------------------------------------------------
     *
     * Each thread has its own Stack.
     *
     * Whenever a method is called:
     * - A Stack Frame is created.
     *
     * Stack Frame contains:
     *
     * 1. Local Variable Array
     * 2. Operand Stack
     * 3. Frame Data
     *
     * ---------------------------------------
     * Local Variable Array
     * ---------------------------------------
     * - Method parameters
     * - Local variables
     * - Object references
     *
     * ---------------------------------------
     * Operand Stack
     * ---------------------------------------
     * - Used for arithmetic operations
     * - Stores intermediate results
     *
     * ---------------------------------------
     * Frame Data
     * ---------------------------------------
     * - Method return info
     * - Constant pool reference
     *
     * When method execution completes:
     * - Stack frame is removed automatically.
     *
     * ================================================================================
     * 10) EXECUTION ENGINE
     * --------------------------------------------------------------------------------
     *
     * Responsible for executing bytecode.
     *
     * Contains:
     *
     * 1. Interpreter
     *    - Executes bytecode line by line
     *
     * 2. JIT Compiler (Just-In-Time)
     *    - Converts frequently used bytecode to native machine code
     *    - Improves performance
     *
     * 3. Garbage Collector
     *    - Reclaims unused heap memory
     *
     * ================================================================================
     * 11) GARBAGE COLLECTION
     * --------------------------------------------------------------------------------
     *
     * Object becomes eligible for GC when:
     * - No active reference from stack
     * - No static reference
     * - No reference from other objects
     *
     * GC Major Phases:
     *
     * 1. Mark Phase
     *    - Identify reachable objects
     *
     * 2. Sweep Phase
     *    - Remove unreachable objects
     *
     * 3. Compact Phase
     *    - Remove fragmentation
     *
     * Types of GC:
     * - Serial GC
     * - Parallel GC
     * - CMS
     * - G1 (default in modern Java)
     * - ZGC
     * - Shenandoah
     *
     * ================================================================================
     * 12) COMPLETE RUNTIME EXECUTION FLOW
     * --------------------------------------------------------------------------------
     *
     * 1. JVM process created by OS.
     * 2. Heap and Method Area initialized.
     * 3. Main thread created.
     * 4. ClassLoader loads main class.
     * 5. Static initialization runs.
     * 6. main() method stack frame created.
     * 7. Objects created in heap.
     * 8. Methods create new stack frames.
     * 9. Garbage collector runs periodically.
     * 10. Program ends.
     * 11. JVM shuts down.
     *
     * ================================================================================
     * 13) ERROR SCENARIOS
     * --------------------------------------------------------------------------------
     *
     * 1. StackOverflowError
     *    - Stack memory full
     *    - Usually due to deep recursion
     *
     * 2. OutOfMemoryError (Heap)
     *    - Heap space exhausted
     *
     * 3. Metaspace OutOfMemoryError
     *    - Too many classes loaded
     *
     * ================================================================================
     * 14) IMPORTANT INTERVIEW POINTS
     * --------------------------------------------------------------------------------
     *
     * - Stack memory is thread-specific.
     * - Heap memory is shared.
     * - Objects live in Heap.
     * - References live in Stack.
     * - Static variables live in Method Area.
     * - Garbage Collector only cleans Heap.
     * - JVM uses generational GC algorithm.
     * - JIT improves performance using runtime optimization.
     *
     * ================================================================================
     * END OF NOTES
     * ================================================================================
     * */

}
