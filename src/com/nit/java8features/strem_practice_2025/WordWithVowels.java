package com.nit.java8features.strem_practice_2025;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class WordWithVowels {
    public static void main(String[] args) {
        String sentence="I have an apple and orange on the table";
        int k=2;//we have to get which word contain 3 vowels

        final List<String> collect = Arrays.stream(sentence.split(" ")).filter(s -> vowels(s) == k).collect(Collectors.toList());
        System.out.println(collect);

        String name="manojvarmamengani";


        final List<Integer> integers = IntStream.range(0, name.length())
                .filter(i -> "aeiou".contains(String.valueOf(name.charAt(i)))).boxed().toList();

        System.out.println(integers);


    }
    public static long  vowels(String word)
    {
        return Arrays.stream(word.split("")).
                filter("aeiouAEIOU"::contains).count();
    }

}
