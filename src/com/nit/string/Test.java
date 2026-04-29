package com.nit.string;

public class Test {


    public static void main(String[] args) {

        int x=200;
        System.out.println(x);
        modify(x);
        System.out.println(x);

    }

    public static void modify(int x)
    {
        x=x+200;
        System.out.println(x);
    }
}
