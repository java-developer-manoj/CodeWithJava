package com.nit.DSA.TimeComplexity;

public class ForLoopInsideForLoop {
    public static void main(String[] args) {
        int n = 10;


        for (int i = 0; i < n; i++) {      // (n + 1) times

            for (int j = 0; j < n; j++) {  // n * (n + 1) times
                // statement              // n * n times
            }
        }
    }

/*
Total:
(n + 1) + n(n + 1) + n*n
= (n + 1) + (n^2 + n) + n^2
= 2n^2 + 2n + 1

Final Time Complexity:
O(n^2)
*/


}
