package com.nit.abstraction;

interface ObjectClassMethods1 {
void m();

static boolean m11()
{
	System.out.println("hii");
	return false;
}
}
class Test11 implements  ObjectClassMethods1{

	@Override
	public void m() {

	}
}



abstract class Me{
	static boolean m1()
	{

		return false;
	}
}
class You extends Me {


}

public class InterfaceWithObjectClassMethods2 {

	public static void main(String[] args) {

		ObjectClassMethods1 om = new Test11();
		om.hashCode();
		om.equals(null);
		om.getClass();
		om.toString();
		System.out.println(ObjectClassMethods1.m11());



	}

}
