package com.nit.garbagecollector;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Customer {
	
	private int id;
	private String name;
	public Customer(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

    @Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + "]";
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}
}
