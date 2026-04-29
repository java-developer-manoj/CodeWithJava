package com.nit.DSA.TimeComplexity;

public class SingleForLoop {
    public static void main(String[] args) {
        int n = 10;


        for (int i = 0; i < n; i++) {   // (n + 1) times (condition check)
            // statement               // n times (execution)
        }
    }

/*
Total:
(n + 1) + n
= 2n + 1

Final Time Complexity:
O(n)
*/


}
