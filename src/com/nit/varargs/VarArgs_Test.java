package com.nit.varargs;

public class VarArgs_Test {


    void m(int... a) { }
    void m(String... a) { }


    <T> void print(T... values) {
        for (T v : values) {
            System.out.println(v);
        }
    }

    void m1(int... x) {
        System.out.println(x); // prints reference
    }



    public static void main(String... args) {

        VarArgs_Test vt=new VarArgs_Test();
      //  vt.m(); error:ambiguity issue

        vt.print(1, 2, 3);
        vt.print("A", "B");
        vt.print(1, "Hello", 2.5);

        System.out.println(args.length);
        vt.m1(20);

    }
}
