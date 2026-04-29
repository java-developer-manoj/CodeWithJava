package com.nit.DSA.TimeComplexity;

public class IncreasingTriangle {
    public static void main(String[] args) {
        int n = 5;


        for (int i = 0; i < n; i++) {       // (n + 1)
            for (int j = 0; j <= i; j++) {  // j depends on i
                // statement
            }
        }
    }

/*
i runs → n times

j runs:
i = 0 → 1
i = 1 → 2
i = 2 → 3
...
i = n-1 → n

so:
1 + 2 + 3 + ... + n

= n(n+1)/2

= n^2/2

Total:
(n + 1) + n(n+1)/2

Final:
O(n^2)
*/


}
