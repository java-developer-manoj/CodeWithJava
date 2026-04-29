package com.nit.collection.set;

import java.util.HashSet;

public class HashSet_Add_AddAll_RemoveAll_RetainAll {

	public static void main(String[] args) {

		// creating two hashSet objects
		HashSet<String> hashSet1 = new HashSet<String>();
		HashSet<String> hashSet2 = new HashSet<String>();

		hashSet1.add("Hyderabad");
		hashSet1.add("Delhi");
		hashSet1.add("Amaravathi");
		hashSet1.add("Chennai");
		hashSet1.add("Kashmir");
		hashSet1.add("Jammu");
		System.out.println("HashSet1 :");
		hashSet1.forEach(System.out::println);
		

		hashSet2.add("Ameerpet");
		hashSet2.add("New Delhi");
		hashSet2.add("Vizag");
		hashSet2.add("Kolkata");
		hashSet2.add("Jammu");
		System.out.println("HashSet2 :");
		hashSet2.forEach(System.out::println);

		hashSet1.addAll(hashSet2);
		System.out.println("After Hashset1 AddAll Hashset2");
		hashSet1.forEach(System.out::println);

		hashSet1.removeAll(hashSet2);
		System.out.println("After Hashset1 RemoveAll Hashset2");
		hashSet1.forEach(System.out::println);

		hashSet1.retainAll(hashSet2);
		System.out.println("After RetainAll Hashset1");
		hashSet1.forEach(System.out::println);

	}

}
