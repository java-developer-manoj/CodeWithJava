package com.nit.collection.list;

import java.util.LinkedList;

public class ListListAddAndFetchAndReplace {

	public static void main(String[] args) {

		LinkedList<String> li = new LinkedList<String>();
		li.push("Manoj");
		li.add("Nithin");
		li.add("Raj");
		li.add("Anji");
		li.add("Kittu");
		li.add("Anil");
		li.add("Ani");
		li.forEach(System.out::println);
		System.out.println("--------------");
		li.set(5, "Venky");
		li.set(6, "Anil");

		li.forEach(System.out::println);
		

	}

}
