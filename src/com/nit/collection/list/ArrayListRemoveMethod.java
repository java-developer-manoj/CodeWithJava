package com.nit.collection.list;

import java.util.ArrayList;

public class ArrayListRemoveMethod {

	public static void main(String[] args) {

		ArrayList<String> al = new ArrayList<String>();
		al.add("Laptop");
		al.add("Mobile");
		al.add("Watch");
		al.add("Buds");
		al.add("TV");

		al.add(1,"hi");


		System.out.println("Before remove elements:");
		System.out.println(al.size());
		al.forEach(System.out::println);

		al.remove("Laptop");
		al.remove(0);
		al.remove(1);
		System.out.println("After remove elements:");
		System.out.println(al.size());
		al.forEach(System.out::println);

		ArrayList<Integer> a = new ArrayList<>();

		a.add(10);
		a.add(20);
		a.add(30);
		a.forEach(System.out::println);

	}

}
