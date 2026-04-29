package com.nit.exceptionhandling;

import java.io.FileNotFoundException;
import java.io.IOException;

class Car {

	public void m1() throws FileNotFoundException {
	}

}

class Engine extends Car {
	@Override
	public void m1()
	{
		/*
		 * Error : ----- Because FileNotFoundException is the sub class ,IOException is
		 * super class
		 * 
		 * while overriding the super class method throwing any checked exception then
		 * the subclass method may or may not throw any exception but if child class
		 * method throw exception that must be same or child of that super class method
		 * checked exception and arithmetic exception
		 */
	}

}

public class CheckedExceptionWithMethodOverriding2 {
	public static void main(String[] args) {

	}
}
