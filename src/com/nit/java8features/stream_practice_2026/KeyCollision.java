package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class KeyCollision {
    public static void main(String[] args) {

         List<String> stringList = List.of("apple", "ant", "banana", "bat","animal");
        final Map<Character, String> collect = stringList.stream().collect(Collectors.toMap(
                a -> a.charAt(0),
                Function.identity(),
                (a, b) -> a + "-" + b
        ));

        System.out.println(collect);
    }
}
