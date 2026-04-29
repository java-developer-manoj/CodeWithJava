package com.nit.multithreading;

public class LambdaWithThreadWithoutReference {

	public static void main(String[] args) {

		new Thread(() -> System.out.println(Thread.currentThread().getName()), "child").start();

		new Thread(() -> {
            String name = Thread.currentThread().getName();
            System.out.println("Thread name : " + name);
        }, "child").start();
		String name = Thread.currentThread().getName();
		System.out.println("Thread name : " + name);
	}

}
