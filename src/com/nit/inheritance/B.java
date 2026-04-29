package com.nit.inheritance;

 class A {

	public A(int a)
	{
		System.out.println("A "+a);
	}


}

 public class B extends A{

	 public B()
	 {
		 super(10);

	 }


	 public B(int b)
	 {
		 super(b);
	 }

	 public static void main(String[] args) {

		 B b=new B(30);
		 B b1=new B();
	}

 }
