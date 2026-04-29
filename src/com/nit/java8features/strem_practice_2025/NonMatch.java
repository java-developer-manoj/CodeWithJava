package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class NonMatch {
    public static void main(String[] args) {
         List<Integer> integers = List.of(1, 3, 5);
         boolean b = integers.stream().noneMatch(s -> s % 2 == 0);
        System.out.println(b);
    }
}
