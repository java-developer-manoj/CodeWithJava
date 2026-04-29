package com.nit.map;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Set;

public class LinkedHashMap_KeySet_Values_EntrySet {

	public static void main(String[] args) {
		LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();

		addEntry(map, "Nithin", 98);
		addEntry(map, "Anji", 95);
		addEntry(map, "Venky", 92);
		addEntry(map, "Manoj", 91);
		addEntry(map, "Raju", 93);
		displayKeySet(map);
		displayValues(map);
		displayEntrySet(map);

	}

	private static void displayEntrySet(LinkedHashMap<String, Integer> map) {

		for (Entry<String, Integer> m : map.entrySet()) {
			System.out.println(m.getKey() + " : " + m.getValue());
		}

	}

	private static void displayValues(LinkedHashMap<String, Integer> map) {

		Collection<Integer> col = map.values();
		System.out.println(col);
	}

	private static void displayKeySet(LinkedHashMap<String, Integer> map) {
		Set<String> set = map.keySet();
		System.out.println(set);

	}

	private static void addEntry(LinkedHashMap<String, Integer> map, String key, Integer value) {
		map.put(key, value);

	}

}
