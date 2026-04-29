package com.nit.exceptionhandling;

import java.util.Scanner;

class InvalidAgeException extends Exception {

	public InvalidAgeException() {
		super();
	}

	public InvalidAgeException(String message) {
		super(message);
	}

}

public class CustomCheckedException {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		try (sc) {
			System.out.println("Enter Your Age :");
			int age = sc.nextInt();
			if (age < 18) {
				throw new InvalidAgeException("You are not eligible for voting!!!");
			} else if (age >= 18 && age <= 150) {
				throw new InvalidAgeException("You are eligible for voting!!!");

			} else {
				throw new InvalidAgeException("Please enter valid age!!!");

			}

		} catch (InvalidAgeException e) {
			System.out.println(e);
			System.err.println(e.getMessage());
		}
		System.out.println("Program completed!!");
	}

}
