package com.nit.multithreading;

class Tatkal1 implements Runnable {

	@Override
	public void run() {

		String name = Thread.currentThread().getName();
		System.out.println(name + " is booked Tatkal ticket");
	}

}

class General1 implements Runnable {

	@Override
	public void run() {
		String name = Thread.currentThread().getName();
		System.out.println(name + " is booked  General ticket!!");

	}

}

public class ThreadGroup2 {

	public static void main(String[] args) {

		ThreadGroup tatkal = new ThreadGroup("tatkal");
		ThreadGroup general = new ThreadGroup("general");

		Thread t1 = new Thread(tatkal, new Tatkal1(), "Nithin");
		Thread t2 = new Thread(general, new General1(), "Manoj");
		t1.start();
		t2.start();
	}

}
