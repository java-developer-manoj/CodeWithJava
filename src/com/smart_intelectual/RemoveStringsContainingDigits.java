package com.smart_intelectual;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveStringsContainingDigits {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("java", "abc123", "spr11in2g", "test5");
        List<String> collect = words.stream().filter(s -> !s.matches(".*[0-9].*")).toList();
        System.out.println(collect);


        List<String> result = words.stream()
                .map(s -> s.replaceAll("[0-9]", ""))
                .collect(Collectors.toList());

        System.out.println(result);
    }
}

