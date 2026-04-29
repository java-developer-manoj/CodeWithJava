package com.nit.inheritance;

class Parent1 {

    public void m1() {
        System.out.println("m1 method of Parent1");
    }
}

class Child1 extends Parent1{

}


public class NewTest {
    public static void main(String[] args) {
        Child1 ch=new Child1();
        ch.m1();
    }
}
