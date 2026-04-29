package com.nit.abstraction;




public class Demo1{


    public static void main(String[] args) {
        m1();
    }
    public static void m1(int ...x){
        System.out.println("int,double");
    }
    public static void m1(double ...y){
        System.out.println("double, int");
    }
}
