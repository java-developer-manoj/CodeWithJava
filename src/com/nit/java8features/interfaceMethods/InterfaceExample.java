package com.nit.java8features.interfaceMethods;

interface Vehicle {

    default void start() {
        System.out.println("Vehicle Starting...");
    }

    static void stop() {
        System.out.println("Vehicle Stopped.");
    }
}

class Car implements Vehicle {
}

public class InterfaceExample {

    public static void main(String[] args) {

        Car c = new Car();
        c.start();

        Vehicle.stop();
    }
}
