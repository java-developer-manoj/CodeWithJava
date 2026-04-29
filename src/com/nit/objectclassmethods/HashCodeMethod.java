package com.nit.objectclassmethods;

/*
 * if the two objects are equal by using equals 
 *method the hash code of the both methods are same
 */
public class HashCodeMethod {

	public static void main(String[] args) {

		Integer i1=new Integer(100);
		Integer i2=new Integer(100);


		System.out.println(i1.equals(i2));//true
		System.out.println(i1.hashCode()==i2.hashCode());//true
        System.out.println(i1==i2);//false





		
	}

}
