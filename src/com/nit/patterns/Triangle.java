package com.nit.patterns;

public class Triangle {
    public static void main(String[] args) {

        System.out.println("Left Triangle Filled With Star....");
        System.out.println("===================================\n");

        int n = 8;
        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();


        System.out.println("Reverse Left Triangle Filled With Star....");
        System.out.println("===================================\n");


        for (int i = 1; i <= n; i++) {

            for (int j = i; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();


        System.out.println("Right Triangle Filled With Star....");
        System.out.println("===================================\n");


        for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= n; j++) {

                if (j <= n - i) {
                    System.out.print(" ");
                } else {
                    System.out.print("* ");
                }
            }

            System.out.println();
        }


        System.out.println("Middle Triangle Filled With Star....");
        System.out.println("===================================\n");

        int m = 5;

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= m - i; j++)
                System.out.print("  ");

            for (int j = 1; j <= i; j++)
                System.out.print(" * ");

            System.out.println();
        }


        System.out.println("Middle Triangle Filled With Star with Middle Space....");
        System.out.println("===================================\n");

        for (int i = 1; i <= n; i++) {

            // print leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // print stars and inner spaces
            for (int j = 1; j <= i; j++) {

                if (j == 1 || j == i || i == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }

            }

            System.out.println();
        }


        System.out.println("Reverse Middle Triangle Filled With Star with Middle Space....");
        System.out.println("===================================\n");



            for (int i = 1; i <= n; i++) {

                // leading spaces
                for (int j = 1; j < i; j++) {
                    System.out.print(" ");
                }

                // stars and inner spaces
                for (int j = 1; j <= n - i + 1; j++) {

                    if (j == 1 || j == n - i + 1 || i == 1) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }

                }

                System.out.println();
            }



    }
}
