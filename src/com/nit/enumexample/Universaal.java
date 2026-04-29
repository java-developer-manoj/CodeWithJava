package com.nit.enumexample;

enum Universaal {


    SUMMER, RAINY, WINTER, SPRING;



     Universaal() {
        System.out.println("1");
    }

    static {
        System.out.println("static block");
    }

    {
        System.out.println("non-static block");
    }

    public static void main(String[] args) {


        System.out.println(Universaal.RAINY);
    }
}



