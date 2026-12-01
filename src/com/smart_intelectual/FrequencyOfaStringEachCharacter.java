package com.smart_intelectual;

import java.util.LinkedHashMap;

public class FrequencyOfaStringEachCharacter {
    public static void main(String[] args) {
        String str="HelloWorld";
        final String[] split = str.split("");
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < split.length; i++) {
            map.put(split[i],map.getOrDefault(split[i],0)+1);
        }
        System.out.println(map);
    }
}
