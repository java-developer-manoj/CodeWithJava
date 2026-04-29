package com.nit.singleton;

/*
 * If we create an object only once for one class then it is called singleton class
 * 
 * if we're declaring only static methods and static variables inside class then we should define constructor as private
 *
 *
 * Singleton
 * --------
 * constructor shd be private
 * create one ref variable with private static volatile;
 * create one factory method to return that object
 * 
 */
public class Singleton {

	private static volatile Singleton object;   // ❗ no final

	private Singleton() {
	}

	public static Singleton getInstance() {

		if (object == null) {

			synchronized (Singleton.class) {

				if (object == null) {
					object = new Singleton();  // assign properly
				}
			}
		}

		return object;
	}

	public static void main(String[] args) {

		Singleton s1 = Singleton.getInstance();
		Singleton s2 = Singleton.getInstance();

		System.out.println(s1 == s2);
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
	}
}
