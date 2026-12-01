
package com.smart_intelectual;

import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class MostFrequentCharacter {
    public static void main(String[] args) {
        String str = "success";
        final String key = Arrays.stream(str.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue()).get().getKey();
        System.out.println(key);
    }
}
