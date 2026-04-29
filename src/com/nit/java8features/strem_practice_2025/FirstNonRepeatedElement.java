package com.nit.java8features.strem_practice_2025;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatedElement {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(4, 5, 6, 4, 5, 7);
        Map<Integer, Long> collect = numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
       for (Map.Entry<Integer,Long> ss:collect.entrySet()){
           if(ss.getValue()==1){
               System.out.println(ss.getKey());
               break;
           }

       }

        Optional<Integer> first = numbers.stream().filter(n -> Collections.frequency(numbers, n) == 1).findFirst();
        System.out.println(first.get());




    }
}
