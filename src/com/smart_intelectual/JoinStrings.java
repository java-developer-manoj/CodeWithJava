package com.smart_intelectual;


import java.util.*;
import java.util.stream.Collectors;

public class JoinStrings {

    public static void main(String[] args) {

        List<String> strings = Arrays.asList("Java", "Stream", "API");

        final String collect = strings.stream().collect(Collectors.joining(" "));
        System.out.println(collect);

    }
}
