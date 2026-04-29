package com.nit.collection.list;

import lombok.Getter;
import lombok.Setter;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

@Setter
@Getter
@SuppressWarnings("serial")
class Product implements Serializable{

	private int productId;
	private String productName;

	public Product(int productId, String productName) {
		super();
		this.productId = productId;
		this.productName = productName;
	}

    @Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + "]";
	}

}

public class ArrayListSerializationAndDeserialization {

	public static void main(String[] args) throws ClassNotFoundException, IOException {

		FileOutputStream fos = new FileOutputStream("C:\\FlieHandling\\New folder\\Product.txt");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		FileInputStream fis = new FileInputStream("C:\\FlieHandling\\New folder\\\\Product.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);

		try (fos; oos; fis; ois) {
			ArrayList<Product> pro = new ArrayList<Product>();
			pro.add(new Product(1, "Laptop"));
			pro.add(new Product(3, "Mobile"));
			pro.add(new Product(2, "Buds"));
			pro.add(new Product(4, "Watch"));
			oos.writeObject(pro);
			System.out.println("Serialization is done!!");

			ArrayList<Product> deserialization = (ArrayList<Product>) ois.readObject();
			System.out.println("DeSerialization is done!!");
			System.out.println(deserialization);
		} catch (IOException e) {
			System.out.println(e);
		}

	}

}
