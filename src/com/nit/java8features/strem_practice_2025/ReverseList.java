package com.nit.java8features.strem_practice_2025;

import java.util.List;
import java.util.stream.IntStream;

public class ReverseList {
    public static void main(String[] args) {

        final List<Integer> integerList = List.of(1, 5, 4, 3, 2, 7, 8, 9);

        IntStream.range(0,integerList.size())
                .map(i->integerList.get(integerList.size()-1-i))
                .forEach(System.out::println);


    }
}
