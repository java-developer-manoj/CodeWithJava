package com.nit.patterns;

public class Squares {
    public static void main(String[] args) {


        System.out.println("Filled With Star....");
        System.out.println("=====================\n");
        for (int i = 0; i <6; i++) {
            for (int j = 0; j <6; j++) {

                System.out.print(" * ");
            }
            System.out.println();
        }

        System.out.println();

        System.out.println("Filled With Numbers 111....");
        System.out.println("=====================\n");

        for (int i = 0; i <6; i++) {
            for (int j = 0; j <6; j++) {

                    System.out.print(" "+(i+1)+" ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("Filled With Numbers 1 to 5....");
        System.out.println("=====================\n");

        for (int i = 0; i <6; i++) {
            for (int j = 0; j <6; j++) {

                System.out.print(" "+(j+1)+" ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Filled With * Halloween....");
        System.out.println("=====================\n");

        for (int i = 0; i <6; i++) {
            for (int j = 0; j <6; j++) {
                if(i==0||i==5||j==0||j==5)
                System.out.print(" * ");
                else System.out.print("   ");
            }
            System.out.println();
        }
        System.out.println();





    }
}
