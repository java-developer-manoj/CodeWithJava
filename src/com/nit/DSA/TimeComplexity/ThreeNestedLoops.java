package com.nit.DSA.TimeComplexity;

public class ThreeNestedLoops {
    public static void main(String[] args) {
        int n = 10;


        for (int i = 0; i < n; i++) {        // (n + 1)
            for (int j = 0; j < n; j++) {    // n * (n + 1)
                for (int k = 0; k < n; k++) { // n * n * (n + 1)
                    // statement             // n * n * n
                }
            }
        }
    }

/*
Total:
(n + 1) + n(n + 1) + n*n(n + 1) + n*n*n
= n + 1 + n^2 + n + n^3 + n^2 + n^3
= 2n^3 + 2n^2 + 2n + 1

Final Time Complexity:
O(n^3)
*/


}
