package com.nit.java8features.optional;

/**
 * ==============================================================
 *                OPTIONAL CLASS - COMPLETE THEORY
 * ==============================================================
 *
 * 1) What is Optional?
 * ---------------------
 * Optional is a container object introduced in Java 8
 * (java.util.Optional) to represent a value that may or may not be present.
 *
 * Instead of returning null, we return Optional.
 *
 *
 * 2) Why Optional Was Introduced?
 * --------------------------------
 * To avoid NullPointerException (NPE).
 * It forces developers to handle absence of value explicitly.
 *
 *
 * 3) How Optional Works?
 * -----------------------
 * Optional can contain:
 *   - A non-null value (Present)
 *   - No value (Empty)
 *
 *
 * 4) Ways to Create Optional
 * ---------------------------
 * Optional.of(value)          → value must NOT be null
 * Optional.ofNullable(value)  → value can be null
 * Optional.empty()            → empty Optional
 *
 *
 * 5) Important Methods
 * ----------------------
 * isPresent()      → Checks if value exists
 * get()            → Returns value (unsafe if empty)
 * ifPresent()      → Executes logic if value exists
 * orElse()         → Returns default value if empty
 * orElseGet()      → Returns default using Supplier
 * orElseThrow()    → Throws exception if empty
 * map()            → Transform value
 * filter()         → Apply condition
 *
 *
 * 6) Best Practices
 * -------------------
 * ✔ Use Optional as return type.
 * ✔ Do not use Optional for fields.
 * ✔ Do not use Optional for method parameters.
 * ✔ Avoid using get() directly.
 * ✔ Prefer orElseGet() for performance.
 *
 *
 * 7) Interview Definition
 * -------------------------
 * Optional is a container object used to represent optional values
 * instead of null references, helping to prevent NullPointerException
 * by enforcing explicit handling of missing values.
 *
 * ==============================================================
 */

public class OptionalTheory {

    public static void main(String[] args) {

        System.out.println("Optional Theory Class");
        System.out.println("Read the comments in this file for full theory explanation.");

           }
}
