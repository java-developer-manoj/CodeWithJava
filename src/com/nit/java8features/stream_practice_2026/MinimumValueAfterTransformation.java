package com.nit.java8features.stream_practice_2026;

import java.util.List;

public class MinimumValueAfterTransformation {
    public static void main(String[] args) {
        final List<Integer> integerList = List.of(5, 10, 15);
        int transform=3;

        final int i = integerList.stream().mapToInt(num -> num * transform).min().getAsInt();
        System.out.println(i);

    }
}
