package com.nit.java8features.strem_practice_2025;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

class Parent{

    private void m1()
    {
        System.out.println("Parent m1 method");
    }

}

class Child extends Parent{

    public void m1()
    {
        System.out.println("Parent m1 method");
    }


}

public class FirstOdd {

    public static void main(String[] args) {


        final List<Integer> list = List.of(2, 7, 8, 2, 1, 3, 4, 56);


//        String s=null;
//        switch (s)
//        {
//            case "a","b"->
//                System.out.println("hii");
//            default -> System.out.println("hlo");
//        }Runtime exception



        final OptionalInt max = list.stream().mapToInt(Integer::intValue).max();
        System.out.println("Max Value : " + max.getAsInt());

        final Optional<Integer> first = list.stream().filter(num -> num % 2 != 0).findFirst();
        System.out.println("First Odd Number : " + first.get());

        String str = "Programming";
        final String[] split = str.split("");

        final String collect = Arrays.stream(split).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet().stream().sorted((a, b) -> Long.compare(b.getValue(), a.getValue())).map(lis -> lis.getKey().repeat(Math.toIntExact(lis.getValue()))).collect(Collectors.joining());

        System.out.println(collect);

    }

}
