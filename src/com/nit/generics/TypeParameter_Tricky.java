package com.nit.generics;

class Test<T> {
    T value;
}

public class TypeParameter_Tricky {
    public static void main(String[] args) {
        Test raw = new Test();
        raw.value = "Hello";

        Test<Integer> gen = raw;
        System.out.println(gen.value);

    }
}



