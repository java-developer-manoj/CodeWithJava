package com.nit.multithreading;

public class RunnableWithLambda {

	public static void main(String[] args) {

		Runnable r = () -> {
			String name = Thread.currentThread().getName();
			System.out.println("Thread Name Is :" + name);
		};
		Thread t = new Thread(r);
		t.setName("Runnable-Lambda");
		t.start();

	}

}
