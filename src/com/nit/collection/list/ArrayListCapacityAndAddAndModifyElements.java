package com.nit.collection.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Vector;

public class ArrayListCapacityAndAddAndModifyElements {

	public static void main(String[] args) {
		ArrayList<String> city = new ArrayList<String>(10);
		// array list with ensure capacity 5 modify the initial capacity
		city.ensureCapacity(5);
		city.add("Hyderabad");
		city.add("Mumbai");
		city.add("Bengaluru");
		city.add("Delhi");
		city.add("Chennai");

		System.out.println(city);
		System.out.println(city.size());
		// storing null and duplicate values and add the values basis on the index

		city.add(1, "Mancherial");
		city.add(5, "Luxettipet");
		city.add(null);
		city.add(null);
		city.add("Mancherial");
		System.out.println(city);

		ArrayList<Object> obj = new ArrayList<Object>();
		obj.add("Fan");
		obj.add(1);
		obj.add('A');
		obj.add(true);
		obj.add(123.0);
		obj.add(null);
		System.out.println(obj);

		ArrayList<Integer> al = new ArrayList<Integer>();

		for (int i = 1; i <= 10; i++) {
			al.add(i);
		}

		al.forEach(System.out::println);
		System.out.println(al);// original data not modified

	}

}
