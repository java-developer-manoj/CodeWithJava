package com.smart_intelectual;


import java.util.Arrays;
import java.util.List;

public class SumOfOddNumbers {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2, 3, 5, 7, 9,10,20);
        final int sum = numbers.stream().filter(n -> n % 2 != 0).mapToInt(Integer::intValue).sum();
        System.out.println(sum);
    }
}

