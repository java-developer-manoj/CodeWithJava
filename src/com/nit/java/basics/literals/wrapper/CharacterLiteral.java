package com.nit.java.basics.literals.wrapper;

public class CharacterLiteral {

	public static void main(String[] args) {

		/*
		 * 48-57 0-9
		 *
		 * 65-90 A-Z
		 *
		 * 97-122 a-z
		 */
		char ch = 'M';
		System.out.println(ch);
		char ch1 = 6553;
		System.out.println(ch1);

		int i='M';
		System.out.println(i);




		/*
		 * int a=97; char ch2=a; Invalid
		 */
		int a = 97;
		char ch2 = (char) a;
		System.out.println(ch2);
		char m = '\n';
		System.out.println(m);

//		for(int k=0;k<=65535;k++)
//		{
//			char n=(char)k;
//			System.out.print(i+" : "+n);
//		}

	}

}
