package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByFirstCharacter {
    public static void main(String[] args) {

        List<String> strings = List.of("apple", "ant", "bat", "ball");

        Map<Character, List<String>> result =
                strings.stream()
                        .collect(Collectors.groupingBy(
                                s -> s.charAt(0)
                        ));

        System.out.println(result);
    }
}
