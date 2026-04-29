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
	
	

}
