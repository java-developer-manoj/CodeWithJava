package com.nit.multithreading;

class BlockLevel {

    public void printNumbers() {
        synchronized (this) {
            for (int i = 0; i <= 10; i++) {
                System.out.println("num :" + i + " | name : " + Thread.currentThread().getName());
            }
        }
    }

}

public class BlockLevelSynchronization {

    public static void main(String[] args) {

        BlockLevel bl = new BlockLevel();
        Runnable r = bl::printNumbers;
        Thread t1 = new Thread(r, "Hi");
        Thread t2 = new Thread(r, "Hello");
        t1.start();
        t2.start();

    }

}
