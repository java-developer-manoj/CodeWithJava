package com.nit.java8features.strem_practice_2025;

import java.util.*;
import java.util.stream.Collectors;

/*
find the first non repeated character in string
 */
public class NonRepeatedCharacterInString {
    public static void main(String[] args) {
        String input="swiss";

        //1st approach
        final List<String> list = Arrays.asList(input.split(""));
        final Optional<String> first = list.stream().filter(i -> Collections.frequency(list, i) == 1).findFirst();
        System.out.println(first.get());

        //2nd approach
        final Character key = input.chars().mapToObj(s -> (char) s)
                .collect(Collectors.groupingBy(i -> i, LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().min(Map.Entry.comparingByValue()).get().getKey();
        System.out.println(key);

    }
}
