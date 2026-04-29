package com.nit.multithreading;

public class ThreadJoin_DeadLock {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("Main method is started!!!");

		Thread t = Thread.currentThread();

		for (int i = 0; i <= 3; i++) {
			System.out.println(i);
			Thread.sleep(750);
		}

		t.join();
		System.out.println("Main method is completed!!!");
	}

}
