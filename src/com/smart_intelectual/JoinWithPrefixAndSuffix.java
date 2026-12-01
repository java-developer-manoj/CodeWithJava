package com.smart_intelectual;

import java.util.*;
import java.util.stream.*;

public class JoinWithPrefixAndSuffix {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("Java", "Spring", "Stream");

        final String collect = list.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(collect);
    }
}

