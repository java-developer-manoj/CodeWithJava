package com.nit.multithreading;


import java.util.function.Consumer;
import java.util.function.Predicate;

class Employee {

    public void getTemp(String name) {
        System.out.println(name);
    }

}


class ThreadClass extends Thread {

    @Override
    public void run() {
        int priority = Thread.currentThread().getPriority();
        System.out.println("child Priority :" + priority);
    }

}

public class ThreadPriority {

    public static void main(String[] args) {

        Thread t = Thread.currentThread();
        t.setPriority(8);
        System.out.println("Main prioriy :" + t.getPriority());

        ThreadClass tc = new ThreadClass();
        tc.setPriority(10);
        tc.start();
    }

}
