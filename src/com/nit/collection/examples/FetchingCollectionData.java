package com.nit.collection.examples;

import java.util.*;

public class FetchingCollectionData {

	public static void main(String[] args) {

		Vector<String> v = new Vector<>();

		v.add("mango");
		v.add("apple");
		v.add("kiwi");

		// -----------------------------------
		// Reverse
		// -----------------------------------
		Collections.reverse(v);
		System.out.println(v);

		// -----------------------------------
		// Sort
		// -----------------------------------
		Collections.sort(v);
		System.out.println(v);

		// -----------------------------------
		// Using Enumeration
		// -----------------------------------
		Enumeration<String> elements = v.elements();

		while (elements.hasMoreElements()) {
			System.out.println(elements.nextElement());
		}

		// -----------------------------------
		// Using Iterator
		// -----------------------------------
		Iterator<String> iterator = v.iterator();

		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}

		// -----------------------------------
		// Using ListIterator (Forward)
		// -----------------------------------
		ListIterator<String> listIterator = v.listIterator();

		while (listIterator.hasNext()) {
			System.out.println(listIterator.next());
		}

		// -----------------------------------
		// Using ListIterator (Backward)
		// -----------------------------------
		while (listIterator.hasPrevious()) {
			System.out.println(listIterator.previous());
		}

		// -----------------------------------
		// Using forEach (Lambda)
		// -----------------------------------
		v.forEach(System.out::println);

		// -----------------------------------
		// Using for loop (index-based)
		// -----------------------------------
		for (int i = 0; i < v.size(); i++) {
			System.out.println(v.get(i));
		}

		// -----------------------------------
		// Using enhanced for-each loop
		// -----------------------------------
		for (String s : v) {
			System.out.println(s);
		}
	}
}
