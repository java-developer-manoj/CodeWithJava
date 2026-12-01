
package com.smart_intelectual;

import java.util.*;

public class MaximumNumber {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(12, 45, 67, 23);

        final Integer max = numbers.stream().max(Comparator.comparing(Integer::intValue)).get();
        System.out.println(max);
    }
}
