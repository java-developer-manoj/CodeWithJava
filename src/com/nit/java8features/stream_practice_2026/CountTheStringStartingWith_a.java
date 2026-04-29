package com.nit.java8features.stream_practice_2026;

import java.util.List;

public class CountTheStringStartingWith_a {
    public static void main(String[] args) {
        final List<String> stringList = List.of("apple", "banana", "avocado", "grape", "apricot");
        long count= stringList.stream().filter(s -> s.startsWith("a")).count();
        System.out.println(count);
    }
}
