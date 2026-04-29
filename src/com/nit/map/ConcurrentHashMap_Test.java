package com.nit.map;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMap_Test {

    public static void main(String[] args) {

        /* =====================================================
         * ConcurrentHashMap Example (WORKS CORRECTLY)
         * ===================================================== */

        System.out.println("===== ConcurrentHashMap =====");

        Map<String, Integer> concurrentMap = new ConcurrentHashMap<>();

        concurrentMap.put("hello", 2);
        concurrentMap.put("Hi", 5);
        concurrentMap.put("Namaste", 3);
        concurrentMap.put("Bagunnara", 4);

        System.out.println("Initial ConcurrentHashMap: " + concurrentMap);

        // Iterating and modifying at the same time
        for (Map.Entry<String, Integer> entry : concurrentMap.entrySet()) {

            //  Allowed: ConcurrentHashMap is FAIL-SAFE
            concurrentMap.put("bolo", 9);

            System.out.println(
                    "Key : " + entry.getKey() +
                            " | Value : " + entry.getValue()
            );
        }

        System.out.println("Final ConcurrentHashMap: " + concurrentMap);


        /* =====================================================
         *  HashMap Example (FAILS WITH EXCEPTION)
         * ===================================================== */

        System.out.println("\n===== HashMap =====");

        Map<String, Integer> hashMap = new HashMap<>();

        hashMap.put("hello", 2);
        hashMap.put("Hi", 5);
        hashMap.put("Namaste", 3);
        hashMap.put("Bagunnara", 4);

        System.out.println("Initial HashMap: " + hashMap);

        try {
            for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {

                //  NOT Allowed: HashMap is FAIL-FAST
                hashMap.put("bolo", 9);

                System.out.println(
                        "Key : " + entry.getKey() +
                                " | Value : " + entry.getValue()
                );
            }
        } catch (Exception e) {
            System.out.println("Exception occurred: " + e);
        }

        System.out.println("Final HashMap: " + hashMap);
    }
}
