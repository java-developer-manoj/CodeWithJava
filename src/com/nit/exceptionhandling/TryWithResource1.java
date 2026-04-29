package com.nit.exceptionhandling;

import java.util.Scanner;

public class TryWithResource1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		try (sc) {
			System.out.println("Enter your roll no :");

			int rollNo = sc.nextInt();
			System.out.println("Your Roll No Is :" + rollNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
