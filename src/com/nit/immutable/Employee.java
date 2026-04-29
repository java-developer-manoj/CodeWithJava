package com.nit.immutable;


/*
Immutable class
---------------

create class as final;
create private final variables;
no setters only getters
*/

/**
 * 1st way
 */


final class Address {

	private final String city;
	private final String state;

	public Address(String city, String state) {
		this.city = city;
		this.state = state;
	}

	public String getCity() { return city; }
	public String getState() { return state; }

	@Override
	public String toString() {
		return "Address{" +
				"city='" + city + '\'' +
				", state='" + state + '\'' +
				'}';
	}
}


public final class Employee {

	private final Integer id;
	private final String name;
	private final Address address;

	public Employee(Integer id, String name, Address address) {
		this.id = id;
		this.name = name;
		this.address = address;
	}

	public Integer getId() { return id; }
	public String getName() { return name; }
	public Address getAddress() {
		return address;
	}

	@Override
	public String toString() {
		return "Employee{" +
				"id=" + id +
				", name='" + name + '\'' +
				", address=" + address +
				'}';
	}
}



/**
 * 2nd way
 */


/**
 *
 * class Address {
 *
 *     private String city;
 *     private String state;
 *
 *     public Address(String city, String state) {
 *         this.city = city;
 *         this.state = state;
 *     }
 *
 *     // setters (mutable)
 *     public void setCity(String city) {
 *         this.city = city;
 *     }
 *
 *     public void setState(String state) {
 *         this.state = state;
 *     }
 *
 *     // getters
 *     public String getCity() {
 *         return city;
 *     }
 *
 *     public String getState() {
 *         return state;
 *     }
 *
 *     @Override
 *     public String toString() {
 *         return "Address{" +
 *                 "city='" + city + '\'' +
 *                 ", state='" + state + '\'' +
 *                 '}';
 *     }
 * }
 *
 *
 * public final class Employee {
 *
 *     private final Integer id;
 *     private final String name;
 *     private final Address address;
 *
 *     // 🔒 Constructor Defensive Copy
 *     public Employee(Integer id, String name, Address address) {
 *         this.id = id;
 *         this.name = name;
 *
 *         // Copying values instead of storing reference
 *         this.address = new Address(address.getCity(), address.getState());
 *     }
 *
 *     public Integer getId() {
 *         return id;
 *     }
 *
 *     public String getName() {
 *         return name;
 *     }
 *
 *     // 🔒 Getter Defensive Copy
 *     public Address getAddress() {
 *         return new Address(address.getCity(), address.getState());
 *     }
 *
 *     @Override
 *     public String toString() {
 *         return "Employee{" +
 *                 "id=" + id +
 *                 ", name='" + name + '\'' +
 *                 ", address=" + address +
 *                 '}';
 *     }
 * }
 *
 *
 *
 *
 */
