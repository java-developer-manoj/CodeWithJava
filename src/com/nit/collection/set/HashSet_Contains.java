package com.nit.collection.set;

import java.util.HashSet;
import java.util.Set;

public class HashSet_Contains {

	public static void main(String[] args) {

		boolean arr[] = new boolean[5];
		Set<Object> hs = new HashSet<>();
		arr[0] = hs.add("Manoj");
		arr[1] = hs.add('A');
		arr[2] = hs.add(123);
		arr[3] = hs.add(null);
		arr[4] = hs.add(new Object());
		arr[4] = hs.add("new Object()");

		
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
		if (hs.contains("Manoj")) {
			System.out.println("Object Manoj is available!!");
		} else {
			System.out.println("Object is not available!!!a");
		}

		hs.forEach(System.out::println);

	}

}
