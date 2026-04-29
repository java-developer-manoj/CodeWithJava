package com.nit.multithreading;

class Join extends Thread {
	@Override
	public void run() {
		for (int i = 0; i <= 3; i++) {
			System.out.println(i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

public class ThreadJoin {

	public static void main(String[] args) throws InterruptedException {

		Join j1 = new Join();
		Join j2 = new Join();
		Join j3 = new Join();

		j1.start();
		j1.join();
		j2.start();
		j3.start();
		System.out.println("Main method completed!!!");

	}

}
