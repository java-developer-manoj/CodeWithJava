package com.nit.exceptionhandling;

import java.util.Scanner;


class GreaterMarksException extends RuntimeException {
	public GreaterMarksException() {
		super();
	}

	public GreaterMarksException(String message) {
		super(message);
	}
}

public class CustomUncheckedException {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		try (sc) {
			System.out.println("Enter your marks :");
			int marks = sc.nextInt();
			if (marks > 100) {
				throw new GreaterMarksException("Invalid Marks!!");
			} else {
				throw new GreaterMarksException("Your Marks are :" + marks);

			}

		} catch (GreaterMarksException e) {
			System.err.println("Marks must be less than or equal to 100");
			System.err.println(e.getMessage());
			System.out.println(e);
		}

	}

}
