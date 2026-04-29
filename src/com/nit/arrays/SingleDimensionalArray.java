package com.nit.arrays;

/**
 * =======================================
 * SINGLE DIMENSIONAL ARRAY (1D ARRAY)
 * =======================================
 *
 * SYNTAX:
 * int[] a = new int[5];
 *
 * POSSIBLE:
 * - Declaration
 * - Initialization using new
 * - Initialization using literals
 *
 * IMPOSSIBLE:
 * - Negative size (runtime error)
 * - Accessing invalid index (runtime error)
 * - Using literals without assignment (compile-time error)
 */
public class SingleDimensionalArray {

    public static void main(String[] args) {

        // -------------------------------
        // VALID DECLARATION
        // -------------------------------
        int[] a;       // preferred
        int b[];       // valid but old style

        // -------------------------------
        // VALID INITIALIZATION
        // -------------------------------
        a = new int[5];   // size known at runtime

        // Assigning values
        a[0] = 10;
        a[1] = 20;

        System.out.println(a[0]); // 10
        System.out.println(a[1]); // 20
        System.out.println(a[2]); // 0 (default value)

        // -------------------------------
        // ARRAY LITERAL (VALID)
        // -------------------------------
        int[] c = {1, 2, 3};

        // Equivalent to:
        // int[] c = new int[3];
        // c[0]=1; c[1]=2; c[2]=3;

        // -------------------------------
        // TWO-STEP LITERAL (VALID)
        // -------------------------------
        int[] d;
        d = new int[]{4, 5, 6};

        // -------------------------------
        // IMPOSSIBLE / INVALID CASES
        // -------------------------------

        // d = {1,2,3}; ❌ compile-time error

        // int[] e = new int[]; ❌ compile-time error

        // int[] f = new int[-5]; ❌ runtime error (NegativeArraySizeException)

        // a[10] = 100; ❌ runtime error (ArrayIndexOutOfBoundsException)

        // -------------------------------
        // NULL ARRAY
        // -------------------------------
        int[] n = null;

        // n[0] = 5; ❌ runtime error (NullPointerException)
    }
}
