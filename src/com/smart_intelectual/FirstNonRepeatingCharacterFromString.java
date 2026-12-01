package com.smart_intelectual;

import java.util.LinkedHashMap;

public class FirstNonRepeatingCharacterFromString {

    public static void main(String[] args) {
        String str = "HHelloWorld";
        final String[] split = str.split("");
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        for (int i = 0; i < split.length; i++) {
            map.put(split[i], map.getOrDefault(split[i], 0) + 1);
        }

        final String key = map.entrySet().stream().filter((k) -> k.getValue() == 1).findFirst().get().getKey();
        System.out.println(key);
    }


}
