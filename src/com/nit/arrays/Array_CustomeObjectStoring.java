package com.nit.arrays;

import java.util.Scanner;

class Product {

	int productId;
	String productName;
	double productPrice;

	public Product(int productId, String productName, double productPrice) {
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

}

public class Array_CustomeObjectStoring {

	public static void main(String[] args) {

		System.out.println("Enter How many Objects You want to Store:");
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt();
		Product arr[] = new Product[size];
		for (int i = 0; i < size; i++) {
			System.out.println("Enter Product Id:");
			int id = sc.nextInt();
			System.out.println("Enter Product Name:");
			String name = sc.next();
			System.out.println("Enter Product Price:");
			double price = sc.nextDouble();
			Product p = new Product(id, name, price);
			arr[i] = p;
			System.out.println("Product stored!!!");
		}

		for (int k = 0; k < arr.length; k++) {
			System.out.println(arr[k]);
		}
		sc.close();

	}

}
