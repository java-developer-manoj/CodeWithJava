package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class OddCheck {
    public static void main(String[] args) {
         List<Integer> integers = List.of(2, 4, 6, 7, 8);
        final boolean b = integers.stream().anyMatch(s -> s % 2 != 0);
        System.out.println(b);

    }
}
