package com.smart_intelectual;

import java.util.HashSet;
import java.util.Set;

public class duplicateList {
    public static void main(String[] args) {

        int[] arr = {1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 7, 8, 9};

        Set<Integer> unique=new HashSet<>();
        Set<Integer> duplicate=new HashSet<>();

        for (int num :arr) {
            if(!unique.add(num)){
               duplicate.add(num);
            }
        }
        System.out.println(duplicate);
    }
}
