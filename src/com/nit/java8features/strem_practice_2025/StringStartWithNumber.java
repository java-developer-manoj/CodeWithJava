package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.Collectors;

public class StringStartWithNumber {
    public static void main(String[] args) {
        List<String> words= List.of("1Apple","2Banana","Mango","5Kiwi");
        final List<String> stringStartWithNumber = words.stream().filter
                        (str -> !str.isEmpty() &&
                                Character.isDigit(str.charAt(0)))
                .collect(Collectors.toList());

        System.out.println(stringStartWithNumber);
    }
}
