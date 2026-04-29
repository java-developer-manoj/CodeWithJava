package com.nit.collection.set;

import java.util.Iterator;
import java.util.TreeSet;

public class Treeset_Add_Retrieve_Ascending_Descending {

	public static void main(String[] args) {

		TreeSet<String> ts = new TreeSet<String>();
		ts.add("Laptop");
		ts.add("Watch");
		ts.add("Fan");
		ts.add("Fridge");
		ts.add("Mobile");
		System.out.println("Ascending order!!!");
		ts.forEach(i -> System.out.println(i));

		TreeSet<String> t = new TreeSet<>();
		t.add("Orange");
		t.add("Mango");
		t.add("Pear");
		t.add("Banana");
		t.add("Apple");
		System.out.println("Descending order!!!");
		Iterator<String> iterator = t.descendingIterator();
		iterator.forEachRemaining(i -> System.out.println(i));

	}

}
