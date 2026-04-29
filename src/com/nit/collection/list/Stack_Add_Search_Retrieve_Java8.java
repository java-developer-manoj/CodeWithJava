package com.nit.collection.list;

import java.util.Stack;

public class Stack_Add_Search_Retrieve_Java8 {

	public static void main(String[] args) {

		Stack<String> st = new Stack<String>();
		// add the elements in to stack by using add method.
		st.add("Hyderabad");
		st.add("Delhi");
		st.add("Chennai");
		st.add("Mumbai");
		st.add("Kolkata");
		st.add("Vizag");
		System.out.println(st);
		// Fetch the elements from the stack by using for each method
		st.forEach(System.out::println);

		String searchElement = "Kolkata";
		int search = st.search(searchElement);

		if (search != -1) {
			System.out.println(searchElement + " Offset position is " + search);

		} else {
			System.out.println("Element Not Fount!!");
		}

		while (!st.isEmpty()) {
			String pop = st.pop();
			System.out.println(pop);
		}
		
		
	}

}
