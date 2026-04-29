package com.nit.multithreading;

class Task implements Runnable {

	@Override
	public void run() {

		System.out.println("Your task is running!!!");
	}

}

public class CreatingThreadByusingRunnableInteface {

	public static void main(String[] args) throws InterruptedException {

		Task t=new Task();
		Thread t1=new Thread(t);
		Thread t2= new Thread(new Task());
		t1.start();
		t2.start();
		
	}

}
