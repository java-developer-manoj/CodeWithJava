package com.nit.collection.list;

import java.util.LinkedList;

public class LinkedList_FirstAndLast_Methods {

	public static void main(String[] args) {

		LinkedList<String> li = new LinkedList<String>();

		li.add("Banana");
		li.add("Mango");
		li.add("Guava");
		li.add("Apple");
		li.add("Orange");
		li.add("Guava");
		System.out.println(li);
		int indexOf = li.indexOf("Guava");

		System.out.println(indexOf);
		li.remove("Guava");

		System.out.println(li);

		li.addFirst("Grapes");
		li.addLast("Kiwi");

		System.out.println(li);

		System.out.println(li.getFirst());
		System.out.println(li.getLast());

		li.removeFirst();
		li.removeLast();
		System.out.println(li);

	}

}
