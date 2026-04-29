package com.nit.arrays;

import java.util.Arrays;

class Flipkart {
	String productName;
	int productQty;
	double productPrice;

	public Flipkart(String productName, int productQty, double productPrice) {
		super();
		this.productName = productName;
		this.productQty = productQty;
		this.productPrice = productPrice;
	}

	@Override
	public String toString() {
		return "Flipkart [productName=" + productName + ", productQty=" + productQty + ", productPrice=" + productPrice
				+ "]";
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getProductQty() {
		return productQty;
	}

	public void setProductQty(int productQty) {
		this.productQty = productQty;
	}

	public double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}

}

public class Array_Flipkart_Product_PriceGreaterThan50000Count {

	public static void main(String[] args) {

		Flipkart f1 = new Flipkart("Mobile", 2, 55000);
		Flipkart f2 = new Flipkart("Laptop", 2, 79000);
		Flipkart f3 = new Flipkart("Watch", 3, 5600);
		Flipkart f4 = new Flipkart("Glasses", 4, 1000);
		Flipkart arr[] = { f1, f2, f3, f4 };

		Flipkart[] result = PriceGreaterThan50000(arr);
		System.out.println(Arrays.toString(result));

	}

	public static Flipkart[] PriceGreaterThan50000(Flipkart arr[]) {
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].getProductPrice() > 50000) {

				count++;
			}
		}
		int flag = 0;
		Flipkart newArr[] = new Flipkart[count];
		for (int i = 0; i < arr.length; i++) {
			if (arr[i].getProductPrice() > 50000) {

				newArr[flag] = arr[i];
				flag++;
			}
		}
		return newArr;
	}
}
