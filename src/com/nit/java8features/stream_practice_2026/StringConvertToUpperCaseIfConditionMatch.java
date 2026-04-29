package com.nit.java8features.stream_practice_2026;

import java.util.List;

public class StringConvertToUpperCaseIfConditionMatch {
    public static void main(String[] args) {
        final List<String> stringList = List.of("john", "jane", "doe", "jack");
        int condition=3;
        final List<String> list = stringList.stream().filter(s -> s.length()> condition).map(String::toUpperCase).toList();
        System.out.println(list);
    }
}
