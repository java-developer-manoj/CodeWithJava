package com.nit.co_variant;



class Parent {
    public Parent m1() {
        return new Parent();
    }
}

class Child extends Parent {
    public Child m1() {
        return new Child();
    }
}

public class Co_Variant_Example {


    public static void main(String[] args) {

        Child child=new Child();
        Child child1=child.m1();

    }
}
