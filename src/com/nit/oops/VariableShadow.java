package com.nit.oops;
/*
 *  Variable Shadow
 *  ----------------
 *  if the instance variable and local variable/parameter 
 *  variable both names then inside the method or inside 
 *  the constructor local variable or parameter variable 
 *  hides the instance variable this concept known as variable shadow
 * 
 * 
 * 
 */
public class VariableShadow {

	public int id=1;
	public String name="Manoj";
	
	public void setEmployee() {
		int id=11;
		String name="Nithin";
		System.out.println("Id :"+id+", Name :"+name);
	}
	
	public static void main(String[] args) {
		
		VariableShadow vs=new VariableShadow();
		vs.setEmployee();

	}

}
