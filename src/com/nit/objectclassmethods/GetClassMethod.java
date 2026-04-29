package com.nit.objectclassmethods;

public class GetClassMethod {

	public static void main(String[] args) {

		GetClassMethod t = new GetClassMethod();
		Class<? extends GetClassMethod> class1 = t.getClass();
        System.out.println(class1);
        
        String name = class1.getName();
        System.out.println(name);
	}

}
