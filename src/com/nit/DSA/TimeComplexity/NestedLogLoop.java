package com.nit.DSA.TimeComplexity;

public class NestedLogLoop {
    public static void main(String[] args) {
        int n = 16;


        for (int i = 0; i < n; i++) {        // (n + 1)
            for (int j = 1; j < n; j *= 2) { // log n (for each i)
                // statement                // n * log n
            }
        }
    }

/*
outer → (n + 1)

inner:
j = 1 → 2 → 4 → 8 → ... → n
so:
log n (for each i)

total inner:
n * log n

Total:
(n + 1) + n(log n + 1) + n log n

≈ n log n

Final:
O(n log n)
*/


}
