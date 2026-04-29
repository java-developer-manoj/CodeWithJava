package com.nit.inheritance;

class Alpha {

    public void fool(String... args) {
        System.out.print("Alpha : foo");
    }

    public void bar(String a) {
        System.out.print("Alpha : bar");
    }
}

class Beta extends Alpha {

    public void foo(String a) {
        System.out.print("Beta : foo");
    }

    @Override
    public void bar(String a) {
        System.out.print("Beta : bar");
    }

    public static void main(String[] argv) {

        Alpha a = new Beta();
        Beta b = (Beta) a;

        a.fool("test");
        b.fool("test");

        a.bar("test");
        b.bar("test");
    }
}

public class TestNew {

    public static void main(String[] args) {

    }
}