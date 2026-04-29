package com.nit.multithreading;

class PrintTable1 {
	public static synchronized void printTable(int num) {
		for (int i = 0; i <= 10; i++) {
			System.out.println(num + "x" + i + "=" + (num * i));
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

public class StaticLevelSynchronization {

	public static void main(String[] args) {

		Thread t1 = new Thread(() -> PrintTable1.printTable(5));

		Thread t2 = new Thread(() -> PrintTable1.printTable(10));

		Thread t3 = new Thread(() -> PrintTable1.printTable(7));

		Thread t4 = new Thread(() -> PrintTable1.printTable(20));
		t1.start();
		t2.start();
		t3.start();
		t4.start();

	}

}
