package com.nit.exceptionhandling;

import java.io.FileNotFoundException;
import java.io.IOException;

public class ExceptionPropagation2 {

	public static void main(String[] args) throws IOException {

		System.out.println("Main method started!!");
		
			m1();
		
		System.out.println("Main method ended!!");

	}

	public static void m1() throws IOException {

		System.out.println("M1 method start!!");
		m2();
		System.out.println("M1 method end!!");
	}

	public static void m2()throws FileNotFoundException {
		System.out.println("M2 method start!!");
		System.out.println("M2 method end!!");
	}

}
