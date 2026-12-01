package com.smart_intelectual;


import java.util.*;

public class RemoveEmptyOrNull {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("java", "", null, "stream");
        final List<String> list1 = list.stream().filter(str -> str != null && !str.isEmpty()).toList();
        System.out.println(list1);
    }
}

