package com.nit.exceptionhandling;

import java.io.FileNotFoundException;
import java.io.IOException;

public class CheckedExceptionWithMethodOverriding1 {
	/*
	 * If the super class override method throwing checked exception then the
	 * overridden method of sub class may throw or may not throw any exception.but
	 * if sub class overridden method throwing any exception that must be same or
	 * child class of that exception.
	 * 
	 */
	class Parent {

		public void m1() throws IOException {

		}

	}

	class Child extends Parent {
		@Override
		public void m1() throws FileNotFoundException {

		}

	}

	public static void main(String[] args) {

	}

}
