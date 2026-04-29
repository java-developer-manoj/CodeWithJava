package com.nit.map;

import java.util.HashMap;

public class HashMap_Insert_Search_Remove_Fetch {

	public static void main(String[] args) {

		HashMap<String, Integer> map = new HashMap<>(10, 0.75f);
		map.put("One", 1);
		map.put("Two", 2);
		map.put("Three", 3);
		map.put("Four", 4);
		map.put("Five", 5);
		map.put("Six", 6);

		String key = "One";
		if (map.containsKey(key)) {
			System.out.println(key + " Value  is: " + map.get(key));
		} else {
			System.out.println(key + " is not available");
		}

		Integer value = 5;
		if (map.containsValue(value)) {
			System.out.println("Value " + value + " Is Found!!");
		} else {
			System.out.println("Value " + value + " Is Not Found!!");
		}

		String remove = "Six";
		if (map.containsKey(remove)) {
			 map.remove(remove);
			System.out.println(remove + " is removed Updated HashMap" + map);
		} else {
			System.out.println(remove + "as key is not available");
		}

		String searchKey = "Three";

		Integer val = map.getOrDefault(searchKey, -1);
		System.out.println(searchKey + " Value is " + val);

		
		map.forEach((k,v)->System.out.println(k+" "+v));
	}

}
