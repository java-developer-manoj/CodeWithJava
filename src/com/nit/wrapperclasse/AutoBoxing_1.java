package com.nit.wrapperclasse;

/*
 * Converting primitive data type into
 *  corresponding wrapper object
 * 
 */
public class AutoBoxing_1 {

	public static void main(String[] args) {

		int a = 10;
		Integer b = Integer.valueOf(a);
		System.out.println(a);//10
		System.out.println(b);// 10
		System.out.println(a == b);// true here internally b.intValue() happening means auto unboxing
		System.out.println(b.equals(a));// true
		
		String str="123";
		Integer num = Integer.valueOf(str);
		System.out.println(num);
	
	}

}
