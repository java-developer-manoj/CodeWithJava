package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class ContainsVowel {
    public static void main(String[] args) {
        final List<String> str = List.of("apple", "banana", "Mango","klmn");

        final List<String> list = str.stream().filter(st -> st.matches(".*[aeiouAEIOU].*")).toList();
        System.out.println(list);


    }
}
