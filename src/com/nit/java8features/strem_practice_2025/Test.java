package com.nit.java8features.strem_practice_2025;

class Parent11{
}

class Child11 extends Parent11{

}

class Super{
    public Super m1()
    {
        System.out.println("parent m1 method ");
        return this ;
    }
}


class Sub extends  Super{

    @Override
    public Sub m1()
    {
        System.out.println("parent m1 method ");
        return  this ;
    }
}

public class Test {

    public static void main(String[] args) {
        final Sub sub =(Sub) new Sub().m1();
    }

}
