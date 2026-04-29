package com.nit.statica.nonstatic;

/*
 * In java we have 2 types of primitive data types
 * 1.primitive variables
 * 2.non primitive variables
 * 
 * 1.primitive variables
 * ---------------------
 * In java we have 8 types of primitive data 
 * types by using those primitive data type if
 *  we declare any variable is called primitive variables
 *  
 *  2.Non Primitive variables
 *  -------------------------
 *  if we define any variable with predefined/user 
 *  defined class name then it is called non-primitive
 *   variable or reference variable
 *  
 */
public class StaticAndNonStatic {

	static int x=10;//Here int is the primitive data type x is the primitive variable
	int y=20;
	public static void main(String[] args) {
		System.out.println(x);
		/* System.out.println(y);Error
		 * we can't access the non static field without object*/
		StaticAndNonStatic sn=new StaticAndNonStatic();
		System.out.println(sn.y);//here sn is the reference variable and StaticAndNonStatic is the class name
	}

}
