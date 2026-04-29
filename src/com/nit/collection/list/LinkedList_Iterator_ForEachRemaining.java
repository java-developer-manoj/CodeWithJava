package com.nit.collection.list;

import java.util.Iterator;
import java.util.LinkedList;

class Dog {
	String name;

	public Dog(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Dog [name=" + name + "]";
	}
	
}

public class LinkedList_Iterator_ForEachRemaining {

	public static void main(String[] args) {

		LinkedList<Dog> dog = new LinkedList<Dog>();
		dog.add(new Dog("Tommy"));
		dog.add(new Dog("Joosy"));
		dog.add(new Dog("Loosiee"));
		dog.add(new Dog("Puppy"));
		dog.add(new Dog("Rosiee"));

		Iterator<Dog> iterator = dog.iterator();
		while (iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		System.out.println("------------------");
		
		dog.forEach(System.out::println);
		System.out.println("------------------");

		System.out.println(dog.get(4).name);

	}

}
