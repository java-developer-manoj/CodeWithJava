package com.smart_intelectual;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 4, 4, 5};
        Set<Integer> unique = new HashSet<>();

        for (int num : arr) {
            unique.add(num);
        }

        System.out.println(unique);

    }
}
