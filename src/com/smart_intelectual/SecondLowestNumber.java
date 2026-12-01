package com.smart_intelectual;



import java.util.*;

public class SecondLowestNumber {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(3, 1, 2, 4, 5);
        final Integer i = numbers.stream().sorted().skip(1).findFirst().get();
        System.out.println(i);
    }
}
