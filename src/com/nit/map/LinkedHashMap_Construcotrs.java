package com.nit.map;

import java.util.LinkedHashMap;

public class LinkedHashMap_Construcotrs {

	public static void main(String[] args) {
		// default constructor
		LinkedHashMap<String, Integer> map1 = new LinkedHashMap<String, Integer>();
		addKeyValue(map1, "Three", 3);
		addKeyValue(map1, "Two", 2);
		addKeyValue(map1, "One", 1);
		// inital capacity 16
		LinkedHashMap<String, Integer> map2 = new LinkedHashMap<String, Integer>(16);
		addKeyValue(map2, "Four", 4);

		// inital capacity 16 with load factor 0.75f
		LinkedHashMap<String, Integer> map3 = new LinkedHashMap<String, Integer>(16, 0.75f);
		addKeyValue(map3, "Five", 5);

		// inital capacity 16 with load factor 0.75f accessOrder true
		LinkedHashMap<String, Integer> map4 = new LinkedHashMap<String, Integer>(16, 0.75f, true);
		addKeyValue(map4, "Six", 6);
		// copy constructor
		LinkedHashMap<String, Integer> map5 = new LinkedHashMap<String, Integer>(map4);
		addKeyValue(map5, "Seven", 7);

		showMap("LinkedHashMap1 :", map1);
		showMap("LinkedHashMap2 :", map2);
		showMap("LinkedHashMap3 :", map3);
		showMap("LinkedHashMap4 :", map4);
		showMap("LinkedHashMap5 :", map5);

	}

	private static void showMap(String msg, LinkedHashMap<String, Integer> map) {
		System.out.println(msg);
		map.forEach((k, v) -> System.out.println(k + " : " + v));
	}

	private static void addKeyValue(LinkedHashMap<String, Integer> map, String key, Integer value) {

		map.put(key, value);
	}

}
