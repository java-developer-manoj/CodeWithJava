package com.nit.abstraction;

interface Inter {

	default void marksImportant() {
		System.out.println("Default method of Interface");
	}

}

class SSC {

	public void marksImportant() {

		System.out.println("Concrete method of Class");
	}
}

class Job extends SSC implements Inter {

}

public class ClassMethodVsInterfaceMethod {

	public static void main(String[] args) {

		Job job = new Job();
		job.marksImportant();
	}

}
