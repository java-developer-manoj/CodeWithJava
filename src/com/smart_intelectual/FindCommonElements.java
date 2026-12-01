
package com.smart_intelectual;

import java.util.*;

public class FindCommonElements {
    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6);
        final List<Integer> integers = list1.stream().filter(list2::contains).toList();
        System.out.println(integers);

    }
}

