package com.nit.inheritance;

class H{
	static void m1()
	{
		System.out.println("Super class static method ");
	}
}
class I extends H{
	
	

}

public class StaticMethodWithInheritance {

	public static void main(String[] args) {

		H hh=new H();
		hh.m1();
		H.m1();
		
		H h=new I();
		h.m1();
		
		I i=new I();
		i.m1();
		I.m1();
	}

}
