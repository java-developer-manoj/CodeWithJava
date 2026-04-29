package com.nit.multithreading;

class PrintTable {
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

public class ProblemWithObjectLevelSynchronization {

	public static void main(String[] args) {

		PrintTable table1 = new PrintTable();
		PrintTable table2 = new PrintTable();

		Thread t1 = new Thread(() -> table1.printTable(5));

		Thread t2 = new Thread(() -> table1.printTable(10));

		Thread t3 = new Thread(() -> table2.printTable(7));

		Thread t4 = new Thread(() -> table2.printTable(20));
		t1.start();
		t2.start();
		t3.start();
		t4.start();

	}

}
