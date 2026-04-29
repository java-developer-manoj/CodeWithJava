package com.nit.DSA.TimeComplexity;

public class MixedLoop {
    public static void main(String[] args) {
        int n = 10;
        for (int i = 1; i < n; i = i * 2) {   // log n
            for (int j = 0; j < n; j++) {     // n
                // statement
            }
        }
    }

/*
outer → log n
inner → n

Total:
n * log n

Final:
O(n log n)
*/


}
