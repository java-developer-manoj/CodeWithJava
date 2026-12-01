
package com.smart_intelectual;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterCountIgnoreCase {

    public static void main(String[] args) {

        String str = "Java";

        final String[] split = str.split("");
        final Map<String, Long> collect = Arrays.stream(split).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect);
    }
}
