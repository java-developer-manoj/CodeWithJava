package com.nit.patterns;

public class NumberTriangle {
    public static void main(String[] args) {

        int n=5;
        System.out.println("Printing same num in for row!!\n");

        for (int i = 1; i <=n; i++) {

            for (int j = 1; j <=i; j++) {
                System.out.print(i+" ");
            }
            System.out.println();
        }

        System.out.println("Printing Seq num  row!!\n");

        for (int i = 1; i <=n; i++) {

            for (int j = 1; j <=i; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }

        System.out.println(" Reverse Number Triangle!!!\n");

        for (int i = 1; i <=n; i++) {

            for (int j = 1; j <=n+1-i; j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }


        System.out.println("Floyd’s Triangle!!\n");

        int num=1;
        for (int i = 1; i <=n; i++) {

            for (int j = 1; j <=i; j++) {
                System.out.print(num+" ");
                num++;
            }
            System.out.println();
        }


        System.out.println("Binary Triangle!!");



        for (int i = 0; i <n; i++) {

            for (int j = 0; j <=i; j++) {
                if(i==j||(i+j)%2==0)
                    System.out.print(1+" ");
                else
                    System.out.print(0+" ");
            }
            System.out.println();
        }


        System.out.println("Palindrome Number Pyramid!!!!!");

        int s=9;

        for (int i = 0; i <=(s/2); i++) {

            for (int j = 0; j <(s/2)-i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <=i; j++) {
                System.out.print(j+1);
            }

            for (int j = i - 1; j >= 0; j--) {
                System.out.print(j + 1);
            }


            System.out.println();
        }


        System.out.println("Alphabet Triangle!!!");


        for (int i = 0; i < n; i++) {
            char ch='A';
            for (int j = 0; j <=i; j++) {
                System.out.print(Character.valueOf((char) (ch+j)));
            }
            System.out.println();
        }

        System.out.println("Reverse Alphabet Triangle!!");

        for (int i = 0; i < n; i++) {
            char ch='A';
            for (int j = 0; j <n-i; j++) {
                System.out.print(Character.valueOf((char) (ch+j)));
            }
            System.out.println();
        }

        System.out.println("Left Sandglass Pattern!!!!");


        for (int i = 0; i < n; i++) {

            for (int j = 0; j <i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j < n-i; j++) {
                System.out.print("*");
            }

            System.out.println();

        }

        for (int i = n-2; i>=0; i--) {

            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            for (int j = 0; j <n-i; j++) {
                System.out.print("*");
            }

            System.out.println();

        }


        System.out.println("X Pattern!!!");

        for (int i = 1; i <=5; i++) {

            for (int j = 1; j <=5; j++) {
                if(i==j||(i+j)==n+1) {
                    System.out.print("* ");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        System.out.println("Butterfly Pattern!!!");


        int p = 8;

// Top part
        for (int i = 0; i < p/2; i++) {

            // left stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            // middle spaces
            for (int j = 0; j < p - 2*(i+1); j++) {
                System.out.print(" ");
            }

            // right stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

// Bottom part
        for (int i = p/2 - 2; i >= 0; i--) {

            // left stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            // middle spaces
            for (int j = 0; j < p - 2*(i+1); j++) {
                System.out.print(" ");
            }

            // right stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
        

    }
}
