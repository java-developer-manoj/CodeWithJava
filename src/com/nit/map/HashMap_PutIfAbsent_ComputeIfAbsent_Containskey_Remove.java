package com.nit.map;

import java.util.HashMap;
import java.util.Map.Entry;

public class HashMap_PutIfAbsent_ComputeIfAbsent_Containskey_Remove {

	public static void main(String[] args) {

		HashMap<String, String> map = new HashMap<String, String>();
		map.put("key1", "value1");
		map.put("key2", null);
		map.put("key3", "value3");
		map.put("key4", "value4");
		System.out.println("dispaly after adding null as value:");
		dispalyHashMap(map);// dispaly after adding null as value

		// remove key
		String removeKey = "key2";
		if (map.containsKey(removeKey)) {
			map.remove(removeKey);
			System.out.println("After remove " + removeKey + "HashMap !");
			dispalyHashMap(map);

		} else {
			System.out.println(removeKey + " Is not available !!");
		}

		// inserting new entry using computIfAbsent

		String key = "key5";
		String value = "value5";

		map.computeIfAbsent(key, k ->value);
		System.out.println("Display after computeIfAbsent method");
		dispalyHashMap(map);

		// insert entry by using putIfAbsent
		map.putIfAbsent("key1", "value6");//it will not insert because key1 is already available
		System.out.println("Display after putIfAbsent method");
		dispalyHashMap(map);
		
	}

	private static void dispalyHashMap(HashMap<String, String> map) {

		for (Entry<String, String> m : map.entrySet()) {
			System.out.println(m.getKey() + " : " + m.getValue());
		}

	}

}
