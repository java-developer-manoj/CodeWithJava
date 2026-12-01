package com.smart_intelectual;


import java.util.Arrays;
import java.util.List;

public class ContainsVowels {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("sky", "try", "why", "apple","Ae");

        final List<String> list1 = list.stream().filter(s -> s.matches(".*[aeiouAEIOU].*"))
                .toList();
        System.out.println(list1);
    }
}

