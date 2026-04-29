package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class PeekWithoutTerminalOperation {
    public static void main(String[] args) {
        final List<Integer> integers = List.of(1, 2, 3, 4);
         integers.stream().peek(System.out::println);
    }
}
