package com.nit.arrays;

/**
 * ======================================================
 * MULTI-DIMENSIONAL & JAGGED ARRAYS
 * ======================================================
 *
 * Java DOES NOT support true matrices.
 * It uses ARRAY OF ARRAYS.
 *
 * TYPES:
 * 1. 2D Array
 * 2. 3D Array
 * 3. Jagged Array
 */
public class MultiDimensionalAndJaggedArray {

    public static void main(String[] args) {

        // =================================================
        // 2D ARRAY (ROWS x COLUMNS)
        // =================================================
        int[][] twoD = new int[2][3];

        twoD[0][0] = 1;
        twoD[0][1] = 2;
        twoD[0][2] = 3;

        twoD[1][0] = 4;
        twoD[1][1] = 5;
        twoD[1][2] = 6;

        // Traversing 2D array
        for (int i = 0; i < twoD.length; i++) {
            for (int j = 0; j < twoD[i].length; j++) {
                System.out.print(twoD[i][j] + " ");
            }
            System.out.println();
        }

        // =================================================
        // 3D ARRAY (BLOCK x ROW x COLUMN)
        // =================================================
        int[][][] threeD = new int[3][2][4];

        // Literal initialization
        int[][][] threeDLiteral = {
                { {1,2,3,4}, {1,2,3,4} },
                { {1,2,3,4}, {1,2,3,4} },
                { {1,2,3,4}, {1,2,3,4} }
        };

        System.out.println(threeDLiteral[2][1][3]); // 4

        // =================================================
        // JAGGED ARRAY (Different column sizes)
        // =================================================
        int[][] jagged = new int[3][];

        jagged[0] = new int[2]; // row 0 → 2 columns
        jagged[1] = new int[4]; // row 1 → 4 columns
        jagged[2] = new int[1]; // row 2 → 1 column

        jagged[0][0] = 10;
        jagged[1][3] = 40;
        jagged[2][0] = 99;

        // Traversing jagged array
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.print(jagged[i][j] + " ");
            }
            System.out.println();
        }

        // =================================================
        // IMPOSSIBLE CASES (IMPORTANT)
        // =================================================

        // int[][] a = new int[][3]; ❌ compile-time error
        // int[][][] b = new int[][2][4]; ❌ compile-time error

        // FIRST dimension MUST be specified
        int[][] valid = new int[3][]; // ✔ allowed (jagged)
    }
}
