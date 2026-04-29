package com.nit.java8features.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ArrayHalfLengthCountElement {
    public static void main(String[] args) {
        List<Integer> arr=new ArrayList<>();
        arr.add(3);
        arr.add(3);
        arr.add(4);

        final int key = arr.stream().collect(Collectors.groupingBy(Function.identity()
                        , Collectors.counting())).entrySet().stream().
                filter(s -> s.getValue() > arr.size() / 2)
                .map(Map.Entry::getKey).findFirst().get().intValue();

        System.out.println(key);
    }
}
