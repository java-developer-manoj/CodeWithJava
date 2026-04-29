package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class StreamPeekDebug {
    public static void main(String[] args) {
        List<String> fruits= List.of("Apple","Banana","Mango");
        final List<String> list = fruits.stream().
                peek(fruit-> System.out.println("Before filter :"+fruit)).
                filter(fruit ->fruit.startsWith("A")).
                peek(fruit-> System.out.println("After filter :"+fruit)).
                map(String::toUpperCase).
                peek(fruit-> System.out.println("After UpperCase :"+fruit)).
                collect(Collectors.toList());
        System.out.println(list);




    }
}
