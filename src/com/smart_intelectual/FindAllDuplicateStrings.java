package com.smart_intelectual;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindAllDuplicateStrings {
    public static void main(String[] args) {
        String str = "HHelloWorld";
        final String[] split = str.split("");
        final List<String> list = Arrays.stream(split).collect(Collectors.groupingBy(
                        Function.identity(), Collectors.counting())).entrySet().
                stream().filter(w -> w.getValue() > 1).map(Map.Entry::getKey).toList();
        System.out.println(list);
    }
}
