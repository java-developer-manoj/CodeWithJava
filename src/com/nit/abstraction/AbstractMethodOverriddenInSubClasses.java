package com.nit.abstraction;

abstract class Alpha {
	public abstract void show();

	public abstract void demo();
}

abstract class Beta extends Alpha {

	/*
	 * @Override 
	 * public void show() {
	 * System.out.println("Show method of Beta class");
	 * 
	 * }
	 */

	/*
	 * @Override 
	 * public void demo() {
	 * System.out.println("Demo method of Beta class");
	 * 
	 * }
	 */

}

class Gaama extends Beta {
	@Override
	public void demo() {

		System.out.println("demo method of Gaama class");

	}

	@Override
	public void show() {
		System.out.println("show method of Gaama class");
	}

}

public class AbstractMethodOverriddenInSubClasses {

	public static void main(String[] args) {

		Beta g = new Gaama();
		g.demo();
		g.show();

	}

}
