package com.nit.map;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class HashMap_SetOfKeys_SetOfValues {

	public static void main(String[] args) {

		HashMap<Integer, String> map = new HashMap<Integer, String>();
		map.put(1, "C");
		map.put(4, "C++");
		map.put(3, "Java");
		map.put(2, "Python");
		map.put(5, ".Net");
		Set<Integer> keySet = map.keySet();
		Collection<String> values = map.values();
		System.out.println(keySet);
		System.out.println(values);
		map.forEach((k, v) -> System.out.println(k + " : " + v));

		for (Map.Entry<Integer, String> m : map.entrySet()) {
			System.out.println("Key :" + m.getKey() + " Value : " + m.getValue());
		}
	}
	
	
	

}
