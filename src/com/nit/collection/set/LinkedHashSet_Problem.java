package com.nit.collection.set;

import java.util.LinkedHashSet;

public class LinkedHashSet_Problem {

	public static void main(String[] args) {
		LinkedHashSet<String> lh = new LinkedHashSet<String>();
		lh.add("Laptop");
		lh.add("Phone");
		lh.add("Watch");
		lh.add("Buds");
		lh.add("TV");
		lh.forEach(System.out::println);
		System.out.println("LinkedHashSet Size :" + lh.size());

		String electronic = "Watch";
		if (lh.contains(electronic)) {
			System.out.println(electronic + " is available in the LinkedHashset!!");
		} else {
			System.out.println(electronic + " is not available in the LinkedHashset!!");
		}


		String toRemove = "Laptop";
		lh.remove(toRemove);
		System.out.println("After Removing " + toRemove + "Element from LinkdeHashmap!");
		lh.forEach(System.out::println);
	}

}
