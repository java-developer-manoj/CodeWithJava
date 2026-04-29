package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class AnyMatch {
    public static void main(String[] args) {
        List<Integer> integers = List.of(-3, -7, -11, 14);
        boolean b = integers.stream().anyMatch(n -> n > 0);
        System.out.println(b);

    }
}
