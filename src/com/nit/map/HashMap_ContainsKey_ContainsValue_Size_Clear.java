package com.nit.map;

import java.util.HashMap;
import java.util.NavigableSet;
import java.util.TreeSet;

public class HashMap_ContainsKey_ContainsValue_Size_Clear {

	public static void main(String[] args) {
		HashMap<String, Integer> stringIntegerHashMap = new HashMap<>();
		stringIntegerHashMap.put("a",1);
		stringIntegerHashMap.put("b",3);
		stringIntegerHashMap.put("c",2);

		System.out.println(stringIntegerHashMap.containsKey("a"));
		System.out.println(stringIntegerHashMap.containsValue(1));


		final Integer a = stringIntegerHashMap.get("a");
		System.out.println(a);

		final Integer d = stringIntegerHashMap.getOrDefault("d", 0)+1;
		System.out.println(d);

	}

}
