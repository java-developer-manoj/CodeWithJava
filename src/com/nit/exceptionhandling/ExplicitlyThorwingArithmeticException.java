package com.nit.exceptionhandling;

public class ExplicitlyThorwingArithmeticException {

	public static void main(String[] args) {

		System.out.println("Main method started!!!");

		try {

			throw new ArithmeticException("Don't divide by Zero!");

		} catch (Exception e) {
			e.printStackTrace();// it will provide complete information regarding the exception like exception
								// name,error name,line no,location of the exception
			System.out.println(e/* e */);// it will convert the exception object into string
			System.out.println(e.getMessage());// it will provide only error message
		}
		System.out.println("Main method ended!!!");
	}

}
