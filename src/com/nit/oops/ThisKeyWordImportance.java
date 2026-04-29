package com.nit.oops;

public class ThisKeyWordImportance {

	public int id;
	public String name;

	public void setData(int id, String name) {
		/*
		 * id=id; 
		 * name=name; 
		 * Here our runtime environment will confuse which is instance 
		 * variable which is local variable so this time 
		 * if we print it prints default values.
		 * 
		 * To avoid this problem we use this keyword.
		 * this is used to refers the current class object..
		 * we know that instance variables are part of the object
		 * 
		 * we can't use this keyword in static context
		 * 
		 */
		this.id = id;
		this.name = name;
	}

	public void printData() {
		System.out.println(id + " , " + name);
	}

	public static void main(String[] args) {

		ThisKeyWordImportance tk = new ThisKeyWordImportance();
		tk.setData(1, "Manoj");
		tk.printData();

	}

}
