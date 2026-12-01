
package com.smart_intelectual;

import java.util.*;
import java.util.stream.Collectors;

public class GroupStringsByFirstCharacter {

    public static void main(String[] args) {

        List<String> strings =
                Arrays.asList("apple", "ant", "bat", "ball");

        final Map<Character, List<String>> collect = strings.stream().collect(Collectors.groupingBy(s -> s.charAt(0)));
        System.out.println(collect);
    }
}
