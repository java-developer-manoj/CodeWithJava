package com.nit.java8features.stream_practice_2026;

import java.util.List;
import java.util.stream.Collectors;

public class JoinStrings {
    public static void main(String[] args) {
        final List<String> stringList = List.of("Java", "is", "powerful");
        final String collect = stringList.stream().collect(Collectors.joining(" "));
        System.out.println(collect);
    }
}
