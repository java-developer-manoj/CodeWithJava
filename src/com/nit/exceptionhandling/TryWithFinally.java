package com.nit.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryWithFinally {

	static StringBuilder test() {
		StringBuilder sb = new StringBuilder("Java");
		try {
			return sb;
		} finally {
			sb.append(" World");
		}
	}

	public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter your Id :");
            int num = sc.nextInt();
            System.out.println("Your id is :" + num);
        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        }
		System.out.println(test());//java world

		
		
	}

}
