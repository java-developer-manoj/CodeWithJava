package com.nit.map;

import java.util.HashMap;

public class HashMap_Constructor_Put {

	public static void main(String[] args) {

		// default constructor

		HashMap<String, Integer> map1 = new HashMap<String, Integer>();
		map1.put("Manoj", 12);
		map1.put("Anji", 13);
		map1.put("Venkatesh", 11);
		map1.put("Nithin", 10);
		map1.put("Raju", 9);
		map1.put("Sai", 8);

		System.out.println("HashMap 1:" + map1);

		// intial capacity

		HashMap<String, Integer> map2 = new HashMap<String, Integer>(10);
		map2.put("Manoj", 12);
		map2.put("Anji", 13);
		map2.put("Venkatesh", 11);
		map2.put("Nithin", 10);
		map2.put("Raju", 9);
		map2.put("Sai", 8);

		System.out.println("HashMap 2:" + map1);

		// capacity with load factor
		HashMap<String, Integer> map3 = new HashMap<String, Integer>(10, 0.75f);
		map3.put("One", 1);
		map3.put("Two", 2);
		map3.put("Three", 3);
		map3.put("Four", 4);
		map3.put("Five", 5);
		map3.put("Six", 6);

		System.out.println("HashMap 3 :" + map3);

		// add map in constructor
		HashMap<String, Integer> map4 = new HashMap<String, Integer>(map3);
		map4.put("Seven", 7);
		map4.put("Eight", 8);
		System.out.println("HashMap 4 :" +map4);
	}

}
