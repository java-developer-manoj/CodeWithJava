package com.nit.multithreading;

class Ticket implements Runnable {

	String str;

	Ticket(String str) {
		this.str = str;
	}

	@Override
	public void run() {

		for (int i = 0; i <= 10; i++) {
			System.out.println(str + " " + i);
			try {
				Thread.sleep(750);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

}

public class Theater {

	public static void main(String[] args) {

		Ticket t1 = new Ticket("sell the ticket");
		Ticket t2 = new Ticket("allow the ticket");

		Thread thread1 = new Thread(t1);
		Thread thread2 = new Thread(t2);

		thread1.start();
		thread2.start();
	}

}
