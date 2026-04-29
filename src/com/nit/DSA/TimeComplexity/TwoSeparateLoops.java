package com.nit.DSA.TimeComplexity;

public class TwoSeparateLoops {
    public static void main(String[] args) {
        int n = 10;


        for (int i = 0; i < n; i++) {   // (n + 1)
            // statement               // n
        }

        for (int j = 0; j < n; j++) {   // (n + 1)
            // statement               // n
        }
    }

/*
Total:
(n + 1) + n + (n + 1) + n
= 4n + 2

Final Time Complexity:
O(n)
*/


}
