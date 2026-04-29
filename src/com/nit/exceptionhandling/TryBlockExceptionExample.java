package com.nit.exceptionhandling;

public class TryBlockExceptionExample {

	public static void main(String[] args) {

		/*
		 * If the try block doesn't throw any exception but in the corresponding
		 * catch block we can write Exception and throwable because both are super 
		 * class of all type exceptions whether it is checked or unchecked exception.
		 */
		try {

		} catch (Exception ignored) {

		}

		try {

		} catch (Throwable ignored) {

		}

	}

}
