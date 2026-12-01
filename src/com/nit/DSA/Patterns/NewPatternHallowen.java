package com.nit.DSA.Patterns;

public class NewPatternHallowen {
    public static void main(String[] args) {
        int rows=5;

        for (int i = 1; i <=rows; i++) {

            for (int j = 1; j <=rows-i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <=5; j++) {
                if(i==1 || j==1 || i==rows || j==rows){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }

            }
            System.out.println();

        }
    }
}
