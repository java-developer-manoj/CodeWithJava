package com.nit.objectclassmethods;

/*
 * Finalize
 * --------
 * protected void finalize()throw java.lang.throwable
 * 
 * if the object is eligible for gc then just before object distruction
 * JVM will automatically called finalized method before object distruction
 * all the resources will be closed inside the finalized metod.
 * 
 */

class Student {
	int id;
	String name;

	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}

	@Override
    protected void finalize()  {
		System.out.println("JVM automatically call finalize method!!");
	}

}

public class FinalizeMethod {

	public static void main(String[] args) throws InterruptedException {

		Student st = new Student(1, "Manoj");
		System.out.println(st);

		st = null;
		System.gc();
		Thread.sleep(3000);
		System.out.println(st);
	}

}
