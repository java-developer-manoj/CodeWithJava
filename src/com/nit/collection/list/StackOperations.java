package com.nit.collection.list;

import java.util.Stack;

public class StackOperations {

	public static void main(String[] args) {

		Stack<String> s = new Stack<String>();
		s.push("Venkatesh");
		s.push("Nithin");
		s.push("Manoj");
		s.push("Sai");
		s.push("Sheshi");
		s.push("Raju");
		s.push("Jai");
		System.out.println(s);
		s.forEach(names -> System.out.println(names));
		System.out.println("--------------------");
		while (!s.isEmpty()) {
			System.out.println(s.pop());
		}

		System.out.println("-------------");
		s.push("Kittu");
		s.push("Anji");
		s.push("Shekhar");
		s.push("Anil");
		if (!s.isEmpty()) {
			System.out.println(s.peek());
		} else {
			System.out.println("Stack is empty!");
		}

	}

}
