package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class JoinStrings {
    public static void main(String[] args) {
        List<String> list = List.of("Java", "Stream", "API");
        String collect = list.stream().collect(Collectors.joining(" "));
        System.out.println(collect);
    }
}
