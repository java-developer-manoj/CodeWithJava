package com.nit.inheritance;


class Vehicle{
  public static void run() {
      System.out.println("vehicle is running");
  }
}

class  Bike{
    public static void run() {
        System.out.println("bike is running");
    }
}

class Test /*extends Bike,Vehicle*/{//ambiguity issue

    public static void run() {
        System.out.println("Test is running");
        Vehicle.run();
        Bike.run();
    }
}


public class StaticMethodsWIthInheritance {
    public static void main(String[] args) {
        Test.run();
    }
}
