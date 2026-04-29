package com.nit.multithreading;

class Table {
	public synchronized void printTable(int num) {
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

public class MethodLevelSynchronization {

	public static void main(String[] args) {

		Table table = new Table();

		Thread t1 = new Thread(() -> table.printTable(5));

		Thread t2 = new Thread(() -> table.printTable(10));
		t1.start();
		t2.start();
	}

}
