package com.nit.polymorphism;

class G{
	
	
	public void m1(int... a)
	{
		System.out.println("int");
	}
	
	
	public void m1(char... a)
	{
		System.out.println("char");
	}
	
}
public class MethodOverLoading_8 {

	public static void main(String[] args) {

		G g=new G();
		g.m1();
		g.m1('a');

	}

}
