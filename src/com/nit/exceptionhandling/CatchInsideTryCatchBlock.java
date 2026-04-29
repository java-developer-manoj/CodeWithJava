package com.nit.exceptionhandling;

/*
 * if we place a try catch block inside catch block then it is called catch inside try catch block
 * 
 * it will be execute if we have an exception in outer try block
 */
public class CatchInsideTryCatchBlock {

	public static void main(String[] args) {

		try {
			int x = 10 / 0;
		} catch (ArithmeticException e) {
			System.err.println("Don' divide anynumber by zero");
			try {
				String str = null;
				System.err.println(str.length());
			} catch (NullPointerException e1) {
				System.out.println(e1);
			}
		}

	}

}
