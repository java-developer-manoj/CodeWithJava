package com.nit.DSA.TimeComplexity;

public class TriangleLoop {
    public static void main(String[] args) {
        int n = 5;


        for (int i = 0; i < n; i++) {       // (n + 1)
            for (int j = i; j < n; j++) {   // j depends on i
                // statement
            }
        }
    }

/*
i runs → n+1 times

j runs:
when i = 0 → n times
when i = 1 → (n-1) times
when i = 2 → (n-2) times
...
when i = n-1 → 1 time

so j total:
n + (n-1) + (n-2) + ... + 1

= n(n+1)/2


Total:
(n + 1) + n(n+1)/2

≈ n^2/2 + n

Final:
O(n^2)
*/


}
