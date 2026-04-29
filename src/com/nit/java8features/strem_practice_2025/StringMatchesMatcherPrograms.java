package com.nit.java8features.strem_practice_2025;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringMatchesMatcherPrograms {
    public static void main(String[] args) {
        String str="new hell00o world 123 program aei";
        final String[] split = str.split(" ");

        final List<String> stringContainVowels = Arrays.stream(split).filter(s -> s.matches(".*[aeiouAEIOU].*")).collect(Collectors.toList());
        System.out.println("StringContainVowels :");
        System.out.println(stringContainVowels);

        final List<String> stringContainOnlyVowels = Arrays.stream(split).filter(s -> s.matches("[aeiouAEIOU]+")).collect(Collectors.toList());
        System.out.println("StringContainOnlyVowels :");
        System.out.println(stringContainOnlyVowels);

        final List<String> stringContainOnlyAlphabates = Arrays.stream(split).filter(s -> s.matches("[a-z]+")).collect(Collectors.toList());
        System.out.println("StringContainOnlyAlphabates :");
        System.out.println(stringContainOnlyAlphabates);

        final List<String> stringContainOnlyNumbers = Arrays.asList(split).stream().filter(s -> s.matches("[0-9]+")).collect(Collectors.toList());
        System.out.println("StringContainOnlyNumbers :");
        System.out.println(stringContainOnlyNumbers);


        final Pattern compile = Pattern.compile("[0-9]");

        final List<String> collect = Arrays.asList(split).stream().map(st -> compile.matcher(st).replaceAll("")).collect(Collectors.toList());
        System.out.println(collect);


        final String string = str.replaceAll("[^0-9]", "");
        System.out.println(string);
    }
}
