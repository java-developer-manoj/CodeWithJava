package com.nit.DSA.TimeComplexity;

public class ReverseLogLoop {
    public static void main(String[] args) {
        int n = 16;


        for (int i = n; i > 0; i = i / 2) {
            // statement
        }
    }

/*
i values:
n → n/2 → n/4 → ... → 1

so:
log n steps

Final:
O(log n)
*/


}
