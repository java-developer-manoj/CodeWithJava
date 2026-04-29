package com.nit.collection.list;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class Vector_Retrieve_Operations {

	public static void main(String[] args) {

		Vector<Integer> v = new Vector<Integer>();
		v.add(1);
		v.add(3);
		v.add(5);
		v.add(2);
		v.add(4);

		// By Using ordinary for loop
		for (int i = 0; i < v.size(); i++) {
			System.out.println(v.get(i));
		}
		System.out.println("----------------");

		// By using For each loop

		for (Integer i : v) {
			System.out.println(i);
		}

		System.out.println("----------------");

		// By using Enumeration

		Enumeration<Integer> e = v.elements();
		while (e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		System.out.println("----------------");

		// By using iterator

		Iterator<Integer> itr = v.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("----------------");

		// By using ListIterator
		ListIterator<Integer> ltr = v.listIterator();

		while (ltr.hasNext()) {
			System.out.println(ltr.next());
		}
		
		System.out.println("---------");
		while (ltr.hasPrevious()) {
			System.out.println(ltr.previous());
		}
		
		Integer searchElement=4;
		
		if(v.contains(searchElement))
		{
			System.out.println(searchElement + " is in the index of " + v.indexOf(searchElement));
		}
		
		
	}
	
}
	


