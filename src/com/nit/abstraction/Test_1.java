package com.nit.abstraction;

public class Test_1 {
    static int x=200;
    public  void m1() {
        int x=300;
        System.out.println(x);
        System.out.println(this.x);
    }
    public static void main(String[] args) {
        Test_1 t=new Test_1();
       t.m1();
    }
}
