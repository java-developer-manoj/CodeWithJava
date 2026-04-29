package com.nit.collection.list;

import java.util.Deque;
import java.util.LinkedList;

public class LinkedList_As_a_Deque {

	public static void main(String[] args) {

		Deque<String> li = new LinkedList<String>();
		li.addFirst("Manoj");
		li.addFirst("Venkatesh");
		li.addLast("Nithin");
		li.addLast("Raju");
		System.out.println(li);
		System.out.println("--------------------");
		li.removeFirst();

		li.removeLast();
		System.out.println(li.getFirst());
		System.out.println(li.getLast());
		System.out.println(li);

	}

}
