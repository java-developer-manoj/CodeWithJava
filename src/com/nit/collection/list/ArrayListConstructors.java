package com.nit.collection.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListConstructors {

	public static void main(String[] args) {

		ArrayList<String> li = new ArrayList<String>();
		// no argument constructor initial capacity is 10.
		// after 10 elements it is growable by using this formula
		// 1.5 times of old capacity
		li.add("Manoj");
		li.add("Venky");
		li.add("Kittu");
		li.add("Raj");
		li.add("Shekhar");
		li.add("Anil");
		System.out.println(li);

		
		List<String> list = new ArrayList<String>(20);
		// one argument constructor initial capacity is 20.
		// after 20 elements it is growable by using this formula
		// 1.5 times of old capacity
		list.add("Manoj");
		list.add("Venky");
		list.add("Kittu");
		list.add("Raj");
		list.add("Shekhar");
		list.add("Anil");
		System.out.println(list);

		List<String> list1 = new ArrayList<String>(list);
		// one argument constructor constructor inside collection.

		list1.add("Sai");
		list1.add("Banu");
		list1.add("Raju");
		list1.add("Nari");

		System.out.println(list1);

	}

}
