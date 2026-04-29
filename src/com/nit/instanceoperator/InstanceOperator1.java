package com.nit.instanceoperator;

class A{
	
}
class B extends A{
	
}
class C extends B{
	
}
class D{
	
}
public class InstanceOperator1 {

	public static void main(String[] args) {

		A a1 = new A();
		B b1 = new B();
		B c1 = new C();
		D d1 = new D();

		System.out.println(C.class.getSimpleName());
		
		if(d1 instanceof Object)
		{
			System.out.println("d1 of object");
		}
		if(c1 instanceof B)
		{
			System.out.println("c1 of b");
		}
		if(c1 instanceof A)
		{
			System.out.println("c1 of a");
		}
		if(b1 instanceof A)
		{
			System.out.println("b1 of a");
		}
		if(a1 instanceof Object)
		{
			System.out.println("a1 of object");
		}


		if(c1 instanceof C)
		{
			System.out.println("c1 of C");
		}
		
	}

}
