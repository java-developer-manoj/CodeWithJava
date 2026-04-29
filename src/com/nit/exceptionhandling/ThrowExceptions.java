package com.nit.exceptionhandling;

import java.io.IOException;

/*
 * Without try-catch block we can't write throw key word,we can't throw
 *  any exception any from static and non static block.
 *  
 *  But we can throw any exception from static and non static method by using throw keyword
 */
public class ThrowExceptions {

//	 {
//	 try{
//	  throw new IOException(); //Error
//	 }
//	 catch(Exception e){}
//	 }

	/*
	 * static { throw new IOException();//Error }
	 */

	public static void m1() throws InterruptedException {

		throw new InterruptedException();
	}

	public static void m2() throws IOException {
		throw new IOException();
	}

	public static void m3() {
		throw new ArithmeticException();
	}

	public static void main(String[] args) throws IOException, InterruptedException {
		m1();
		m2();
		m3();
	}

}
