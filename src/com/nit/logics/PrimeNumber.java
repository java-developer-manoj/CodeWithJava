package com.nit.logics;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter How Many Prime Numbers You want!!");
		int num = sc.nextInt();
		for(int i=0;i<num;i++)
		{
			primeNumber(i);
		}
		
	}
	
	public static void primeNumber(int num)
	{
		int count=0;
		if (num != 0 && num != 1) {
		
			for (int i = 1; i <= num; i++) {
                    if(num%i==0) count++;
			}

		}
		if(count==2)
			System.out.println(num);
	}

}
