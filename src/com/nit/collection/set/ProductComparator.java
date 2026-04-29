package com.nit.collection.set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Product {
	private Integer productId;
	private String productName;
	private Double productPrice;

	public Product(Integer productId, String productName, Double productPrice) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productPrice = productPrice;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", productPrice=" + productPrice
				+ "]";
	}

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(Double productPrice) {
		this.productPrice = productPrice;
	}

}

public class ProductComparator {

	public static void main(String[] args) {

		ArrayList<Product> al = new ArrayList<Product>();
		al.add(new Product(1, "Laptop", 70000.0));
		al.add(new Product(5, "Mobile", 50000.0));
		al.add(new Product(4, "TV", 45000.0));
		al.add(new Product(3, "Fridge", 15000.0));
		al.add(new Product(2, "Watch", 1500.0));

        //Based on id ascending
		Comparator<Product> comp1 = Comparator.comparingInt(Product::getProductId);
		Collections.sort(al, comp1);
		System.out.println(al);

        //Based on name ascending
		Comparator<Product> comp2 = Comparator.comparing(Product::getProductName);
		Collections.sort(al, comp2);
		System.out.println(al);



		//Based on id descending
		al.sort(Comparator.comparingInt(Product::getProductId).reversed());
		System.out.println(al);

        //Based on name descending
		al.sort(Comparator.comparing(Product::getProductName).reversed());
		System.out.println(al);
	}

}
