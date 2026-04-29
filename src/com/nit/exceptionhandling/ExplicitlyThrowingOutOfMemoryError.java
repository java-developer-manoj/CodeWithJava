package com.nit.exceptionhandling;

public class ExplicitlyThrowingOutOfMemoryError {

    public static void main(String[] args) {

        System.out.println("Main method started!!");
        try {
            throw new OutOfMemoryError("out of memory error");
        } catch (Error e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Main method ended!!");
    }

}
