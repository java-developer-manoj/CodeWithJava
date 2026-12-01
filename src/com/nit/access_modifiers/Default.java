package com.nit.access_modifiers;

import java.util.ArrayList;
import java.util.Comparator;

class DefaultTest {
    String name;
    String group;
}


public class Default {
    public static void main(String[] args) {
        DefaultTest test = new DefaultTest();
        test.name = "Manoj";// outside the class within the package allowed and
       //in other packages  we can't access default access modifier members

        ArrayList<Integer> list=new ArrayList<>(10);


    }

    void m1() {
        System.out.println("Default method");



    }
}
