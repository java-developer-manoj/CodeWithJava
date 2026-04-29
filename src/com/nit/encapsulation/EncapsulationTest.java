package com.nit.encapsulation;

public class EncapsulationTest {

	public static void main(String[] args) {
		Encapsulation ecp=new Encapsulation(10,"Manoj", "Mancherial");
		System.out.println(ecp);
		
		ecp.setLocation("Hyderabad");
		System.out.println(ecp);
		
		if(ecp.getId()==10)
		{
			System.out.println("Manoj");
		}

	}

}
