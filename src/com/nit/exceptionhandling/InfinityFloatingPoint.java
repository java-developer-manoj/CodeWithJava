package com.nit.exceptionhandling;

public class InfinityFloatingPoint {

	public static void main(String[] args) {
		System.out.println("Main Started");
		System.out.println(10 / 0.0);// +infinity
		System.out.println(-10 / 0.0);// -infinity
		System.out.println(0/0);//Arithmetic exception
		System.out.println(0.0/ 0.0);// Not a number
		System.out.println(0/ 0.0);// Not a number
		System.out.println(10 / 0);// Arithmetic Exception
		System.out.println("Main Ended");
	}

}
