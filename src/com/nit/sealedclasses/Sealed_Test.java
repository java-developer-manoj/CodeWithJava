package com.nit.sealedclasses;


sealed abstract  class Vehicle permits  Car,Bike{


    public void m1(){
        System.out.println("hi");
    };
}
non-sealed class Car extends Vehicle{

}

sealed class Bike extends Vehicle{

}

final class Pulsar extends Bike{

}


public class Sealed_Test {
}
