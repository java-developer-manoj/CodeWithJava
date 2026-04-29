package com.nit.java8features.strem_practice_2025;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringWithBanned {


        public static String mostCommonWord(String paragraph, String[] banned) {

            Set<String> bannedSet = new HashSet<>(Arrays.asList(banned));

            return Arrays.stream(
                            paragraph.replaceAll("[^a-zA-Z ]", " ")
                                    .toLowerCase()
                                    .split("\\s+"))
                    .filter(word -> !bannedSet.contains(word))
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .entrySet()
                    .stream()
                    .max(Map.Entry.comparingByValue())
                    .get()
                    .getKey();

    }
    public static void main(String[] args) {

        final String string = mostCommonWord("Bob hit a ball, the hit BALL flew far after it was hit.", new String[]{"hit"});
        System.out.println(string);

    }
}
