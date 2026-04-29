package com.nit.DSA.TimeComplexity;

public class LogLoop {
    public static void main(String[] args) {
        int n = 16;


        for (int i = 1; i < n; i = i * 2) {
            // statement
        }
    }

/*
i values:
1 → 2 → 4 → 8 → 16

so:
2^k = n

k = log n

Total:
log n

Final:
O(log n)
*/


}
