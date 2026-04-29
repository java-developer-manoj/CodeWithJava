package com.nit.multithreading;

class Tatkal implements Runnable {

	@Override
	public void run() {

		String name = Thread.currentThread().getName();
		System.out.println("Tatkal ticket is booked by :" + name);

	}

}

class General implements Runnable {

	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		System.out.println("General ticket is booked by :" + name);

	}

}

public class RunnableExample {

	public static void main(String[] args) {

		Thread t1 = new Thread(new Tatkal(), "Nithin");
		t1.start();

		Thread t2 = new Thread(new General(), "Manoj");
		t2.start();

	}

}
