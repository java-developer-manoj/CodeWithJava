package com.nit.arrays;

/**
 * ================================
 * ARRAY THEORY - INTERVIEW NOTES
 * ================================
 *
 * 1. Array is a fixed-size, indexed collection of homogeneous elements.
 * 2. Arrays are OBJECTS in Java.
 * 3. Stored in HEAP memory.
 * 4. Reference stored in STACK.
 * 5. Size is fixed once created.
 * 6. Index starts from 0.
 * 7. Java supports:
 *    - Single dimensional arrays
 *    - Multidimensional arrays
 *    - Jagged arrays
 *
 * 8. Arrays provide DEFAULT VALUES (unlike local variables).
 * 9. length is a PROPERTY, not a method.
 * 10. Java arrays are NOT true matrices (array of arrays).
 */
public class ArrayTheory_New {

    public static void main(String[] args) {

        // Declaration (NO memory allocated)
        int[] arr;

        // Initialization (memory allocated in heap)
        arr = new int[3];

        // Default values
        System.out.println(arr[0]); // 0
        System.out.println(arr[1]); // 0
        System.out.println(arr[2]); // 0

        // Arrays are objects
        System.out.println(arr instanceof Object); // true

        // length is a property
        System.out.println(arr.length); // 3

        // arr.length(); ❌ compile-time error
    }
}

