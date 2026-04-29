package com.nit.exceptionhandling;

import java.io.FileNotFoundException;

class Super {

	public void m1() throws FileNotFoundException {
		System.out.println("Super class M1 Method!!");

	}

}

class Sub extends Super {
	@Override
	public void m1()
	{
		/*
		 * If the super class override method doesn't throw checked exception and then the
		 * overridden method of subclass will never allow to throw checked exception we
		 * can throw unchecked exception
		 */
		System.out.println("Sub class M1 Method!!");
	}
}

public class CheckedExceptionWithMethodOverriding {

	public static void main(String[] args) {

	}

}
