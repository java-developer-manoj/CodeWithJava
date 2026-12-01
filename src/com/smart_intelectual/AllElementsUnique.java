package com.smart_intelectual;

import java.util.Arrays;
import java.util.List;

public class AllElementsUnique {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,  2, 3, 4);
        final int beforeDistinct = numbers.size();
        final long count = numbers.stream().distinct().count();
        if (beforeDistinct == count) {
            System.out.println("No Duplicates");
        } else {
            System.out.println(" Duplicates");
        }
    }
}
