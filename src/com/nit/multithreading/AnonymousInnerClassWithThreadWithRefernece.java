package com.nit.multithreading;

public class AnonymousInnerClassWithThreadWithRefernece {

	public static void main(String[] args) {

		Thread t = new Thread(() -> System.out.println("child Thread :" + Thread.currentThread().getName()));

		t.setName("Child-1");
		t.start();
		System.out.println(" Thread :" + Thread.currentThread().getName());

	}

}
