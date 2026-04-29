package com.nit.multithreading;

class Venkatesh extends Thread {

	int count = 0;

	@Override
	public void run() {
		for (int i = 0; i <= 100000; i++) {
			count++;

		}

		System.out.println(Thread.currentThread().getName());
	}

}

public class ThreadPriority_Min_Max {

	public static void main(String[] args) {

		Venkatesh v1 = new Venkatesh();
		Venkatesh v2 = new Venkatesh();
		v1.setPriority(Thread.MIN_PRIORITY);
		v2.setPriority(Thread.MAX_PRIORITY);
		v1.setName("low");
		v2.setName("high");
		v1.start();
		v2.start();

	}

}
