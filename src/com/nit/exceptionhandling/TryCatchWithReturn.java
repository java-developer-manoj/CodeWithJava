package com.nit.exceptionhandling;


class  A{
	static void m1()
	{
		int x=10/0;
		System.out.println("A m1 method");
	}
}
class B{
	static void m2()
	{
		A.m1();
		System.out.println("B m2 method");
	}
}
class C{

static 	void m3()
	{
		try {
			B.m2();
		}catch (ArithmeticException e)
		{

		}
		System.out.println("c m3 method");
	}

}

public class TryCatchWithReturn {

	public static void main(String[] args) {

//		System.out.println("Main method started");
//		System.out.println(m1());
//		System.out.println("Main method ended");
//
//	}
//
//	public static int m1() {
//		try {
//
//			System.out.println("try block");
//			return 10 / 0;
//		} catch (Exception e) {
//			System.out.println("catch block");
//			return 20;
//		}


		C.m3();
	}

}
