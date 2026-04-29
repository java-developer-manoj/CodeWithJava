package com.nit.wrapperclasse;

public class AutoBoxing_4 {

	public static void main(String[] args) {
		
		/*
		 * Integer i1=new Integer(100); Integer i2=new Integer(100);
		 * System.out.println(i1==i2); System.out.println(i1.equals(i2));
		 */
		
		Integer x1 = Integer.valueOf(15);
		Integer x2 = Integer.valueOf(15);
		
		System.out.println(x1==x2);
		System.out.println(x1.equals(x2));
		
		
		Integer y1=new Integer(15);


		System.out.println(x1==y1);

		System.out.println(x1.equals(y1));


		

	}

}
