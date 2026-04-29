package com.nit.java8features.strem_practice_2025;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StringReverse {
    public static void main(String[] args) {

        String str = "Java Programming Language";
        String[] split = str.split("");
        String reduce = Arrays.stream(split).reduce("", (a, b) -> b + a);
        System.out.println(reduce);

       String s="Manoj aei 123 shoaib245 11manoj";

        /**
         * which words contain vowels
         */

        /**
         * which word contain  only vowels
         */

        /**
         * which word contain only digits
         */


        /**
         * which word contain only alphabets
         */

        /**
         * if word contain digit replace with ""
         */
        final String[] split1 = s.split(" ");
        final List<String> collect = Arrays.stream(split1).filter(a -> a.matches("([0-9]+[a-zA-Z]+|[a-zA-Z]+[0-9]+)")).collect(Collectors.toList());
        System.out.println(collect);
    }
}
