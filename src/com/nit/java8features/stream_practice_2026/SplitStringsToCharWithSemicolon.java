package com.nit.java8features.stream_practice_2026;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SplitStringsToCharWithSemicolon {
    public static void main(String[] args) {
        final List<String> stringList = List.of("hello world", "java stream");

        final String collect = stringList.stream().map(s -> s.replaceAll(" ", "")).flatMap(ss -> Arrays.stream(ss.split(""))).collect(Collectors.joining(","));
        System.out.println(collect);
    }
}
