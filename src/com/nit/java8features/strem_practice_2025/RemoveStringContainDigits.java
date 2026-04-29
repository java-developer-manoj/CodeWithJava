package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class RemoveStringContainDigits {
    public static void main(String[] args) {
        final List<String> listOfStrings = List.of("abc", "a1b", "xyz","123");
        final List<String> collect33 = listOfStrings.stream().filter(xy -> xy.matches("[a-z]+")).collect(Collectors.toList());
        System.out.println(collect33);


    }
}
