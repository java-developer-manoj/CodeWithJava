package com.nit.map;

import java.util.Collection;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashTable_Constructor_Add_Iterate {

	public static void main(String[] args) {

		// default capacity 11 loadfactor 0.75
		System.out.println("Default Capacity:");
		Hashtable<String, Integer> ht = new Hashtable<String, Integer>();
		ht.put("One", 1);
		ht.put("Two", 2);
		ht.put("Three", 3);
		ht.put("Four", 4);
		ht.put("Five", 5);
		
		Set<String> keySet = ht.keySet();
		System.out.println("KeySet Method :" + keySet);
		Collection<Integer> values = ht.values();
		System.out.println("Values Method:" + values);

		System.out.println("By using Enumeration");
		Enumeration<String> keys = ht.keys();
		while (keys.hasMoreElements()) {
			System.out.println(keys.nextElement());
		}


		System.out.println("For Each Method :");

		ht.forEach((k, v) -> System.out.println(k + " : " + v));

		// initial capacity 11
		System.out.println("Initial Capacity 11:");

		Hashtable<String, Integer> ht1 = new Hashtable<String, Integer>(10);
		ht1.put("One", 1);
		ht1.put("Two", 2);
		ht1.put("Three", 3);
		ht1.put("Four", 4);
		ht1.put("Five", 5);

		System.out.println("Entry with Iterator :");
		Iterator<Entry<String, Integer>> itr = ht1.entrySet().iterator();

		while (itr.hasNext()) {
			Entry<String, Integer> map = itr.next();

			System.out.println(map.getKey() + " : " + map.getValue());
		}

		// initial capacity 11 with loadFactor 0.75
		System.out.println("Initial Capacity 11 with LoadFactor 0.75:");

		Hashtable<String, Integer> ht2 = new Hashtable<String, Integer>(10, 0.75f);
		ht2.put("One", 1);
		ht2.put("Two", 2);
		ht2.put("Three", 3);
		ht2.put("Four", 4);
		ht2.put("Five", 5);

		System.out.println("Entry with Iterator :");
		Set<Entry<String, Integer>> set = ht2.entrySet();
		Iterator<Entry<String, Integer>> itr1 = set.iterator();

		while (itr1.hasNext()) {
			Entry<String, Integer> map = itr1.next();

			System.out.println(map.getKey() + " : " + map.getValue());
		}

		// Constructor argument as Map
		System.out.println("Constructor argument as Map");
		Hashtable<String, Integer> ht3 = new Hashtable<String, Integer>(ht2);
		System.out.println("For each method :");
		ht3.forEach((k, v) -> System.out.println(k + " : " + v));

	}

}
