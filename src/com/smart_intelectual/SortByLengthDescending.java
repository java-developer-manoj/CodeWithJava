
package com.smart_intelectual;

import java.util.*;

public class SortByLengthDescending {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("a", "bbb", "cc", "dddd");
        final List<String> list1 = list.stream().sorted(Comparator.comparing(String::length).reversed()).toList();
        System.out.println(list1);
    }
}
