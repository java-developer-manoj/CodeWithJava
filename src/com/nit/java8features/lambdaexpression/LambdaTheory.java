package com.nit.java8features.lambdaexpression;

/**
 * ================================
 *          LAMBDA THEORY
 * ================================
 *
 * 1) Lambda Expression introduced in Java 8.
 *
 * 2) It is used to implement Functional Interface.
 *
 * 3) Functional Interface:
 *      - Interface with exactly ONE abstract method.
 *      - Can have multiple default and static methods.
 *
 * 4) Syntax:
 *
 *      (parameters) -> expression
 *      (parameters) -> { block of code }
 *
 * 5) Why Lambda?
 *      - Reduce boilerplate code
 *      - Enable Functional Programming
 *      - Used heavily with Stream API
 *
 * 6) Internal Working:
 *      - Uses invokedynamic JVM instruction
 *      - Does NOT create anonymous inner class
 *      - Uses LambdaMetaFactory
 *
 * 7) Scope Rule:
 *      - Cannot modify local variable (must be effectively final)
 *
 * 8) Difference from Anonymous Class:
 *
 *      Anonymous Class:
 *          - Creates separate class file
 *          - Has its own scope
 *
 *      Lambda:
 *          - No separate class file
 *          - Shares outer scope
 *
 */
public class LambdaTheory {
}

