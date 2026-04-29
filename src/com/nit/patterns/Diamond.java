package com.nit.patterns;

public class Diamond {
    public static void main(String[] args) {

        int n = 8;

        for (int i = 1; i <= 2 * n - 1; i++) {

            int row = (i <= n) ? i : (2 * n - i); // control upper/lower

            // spaces
            for (int j = 1; j <= n - row; j++) {
                System.out.print(" ");
            }

            // stars + hollow
            for (int j = 1; j <= row; j++) {
                if (j == 1 || j == row) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

    }
}
