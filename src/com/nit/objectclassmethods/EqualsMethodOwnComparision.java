package com.nit.objectclassmethods;

class Product {
	public int productId;
	public String productName;

	public Product(int productId, String productName) {
		super();
		this.productId = productId;
		this.productName = productName;
	}

	@Override
	public boolean equals(Object obj) {
		
		/*
		 * here we write logic for only data comparison
		 *  by using equals method so  only equals method return true .. hash code method returns false  
		 *  
		 */
		Product p = (Product) obj;

		if (this.productId == p.productId && this.productName.equals(p.productName)) {
			return true;
		} else {
			return false;
		}
	}

}

public class EqualsMethodOwnComparision {

	public static void main(String[] args) {

		Product p1 = new Product(1, "Laptop");
		Product p2 = new Product(1, "Laptop");

		System.out.println(p1 == p2);// false
		System.out.println(p1.equals(p2));// true
		System.out.println(p1.hashCode() == p2.hashCode());// false

	}

}
