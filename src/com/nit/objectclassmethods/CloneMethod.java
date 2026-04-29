package com.nit.objectclassmethods;

/*
 * Clone()
 * -------
 * clone() is a predefined method of the Object class.
 *
 * It is used to create a copy of an existing object.
 *
 * The class whose object is being cloned must implement
 * the Cloneable marker interface; otherwise,
 * CloneNotSupportedException is thrown.
 *
 * By default, clone() performs a SHALLOW COPY:
 *  - Primitive fields are copied by value.
 *  - Object fields are copied by reference.
 *
 * If the object contains only primitive fields or
 * immutable objects (like String), cloning appears
 * like a deep copy.
 *
 * For a true DEEP COPY, mutable object fields must be
 * cloned manually inside the clone() method.
 *
 */

import java.util.ArrayList;
import java.util.List;

class Employe implements Cloneable {
	Integer id;
	String name;
	Address address;

	@Override
	public String toString() {
		return "Employe{" +
				"id=" + id +
				", name='" + name + '\'' +
				", address=" + address +
				'}';
	}

	@Override
    public Employe clone() {
        try {
            Employe clone = (Employe) super.clone();
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}

class Address {
	String city;

	@Override
	public String toString() {
		return "Address{" +
				"city='" + city + '\'' +
				'}';
	}
}


public class CloneMethod {

	public static void main(String[] args) throws CloneNotSupportedException {

		Employe e1 = new Employe();
		e1.id=10;
		e1.name="Manoj";
		e1.address = new Address();
		e1.address.city = "Hyderabad";

		Employe e2 = e1.clone();
	    e2.id=20;
		e2.name="Shoaib";
		e2.address.city = "Bangalore";

		System.out.println(e1.address.city);
		System.out.println(e2.address.city);

		System.out.println(e1.name);
		System.out.println(e2.name);

		System.out.println(e1.id);//
		System.out.println(e2.id);//
		System.out.println(e1);
		System.out.println(e2);

		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());

	}


}
