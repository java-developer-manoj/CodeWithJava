package com.nit.exceptionhandling;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;


/*
 * whenever we call a method if the method is throwing any checked exception
 *  then the  caller method need to throw the same exception or provide try catch block
 */
public class CallingAMethodWhichTrowsCheckedException {

	public static void m1() throws ArithmeticException {
	}
	public static void main(String[] args) throws  FileNotFoundException {
		m1();
	}
}
