package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class ConvertToUpperCase {

    public static void main(String[] args) {

        List<String> strings = List.of("java", "stream");
        List<String> collect = strings.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(collect);
    }
}
