package com.smart_intelectual;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighestNumber {

    public static void main(String[] args) {
        Integer[] arr = {1, 2, 4, 5, 6, 7, 43, 43, 34, 54, 54};

        Integer secondMax = Arrays.stream(arr)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);

        System.out.println(secondMax);
    }
}
