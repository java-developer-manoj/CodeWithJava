package com.nit.collection.list;

import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedList_ListIterator_Add_Remove {

	public static void main(String[] args) {

		LinkedList<String> city = new LinkedList<String>();

		city.add("Mumbai");
		city.add("Pune");
		city.add("Hyderabad");
		city.add("Delhi");
		city.add("Chennai");
		city.add("Bihar");
		city.forEach(System.out::println);

		System.out.println("----------------------");
		ListIterator<String> ltr = city.listIterator();
		while (ltr.hasNext()) {
			String x = ltr.next();

			if (x.equals("Bihar")) {
				ltr.remove();
			} else if (x.equals("Hyderabad")) {
				ltr.add("Ameerpet");
			} else if (x.equals("Delhi")) {
				ltr.set("New Delhi");

			}
		}
		city.forEach(System.out::println);

	}

}
