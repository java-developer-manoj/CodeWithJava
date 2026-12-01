
package com.smart_intelectual;

import java.util.*;

public class LongestString {

    public static void main(String[] args) {

        List<String> strings =
                Arrays.asList("java", "streams", "api", "learning");

        final String s = strings.stream().max(Comparator.comparing(String::length)).get();
        System.out.println(s);

    }
}
