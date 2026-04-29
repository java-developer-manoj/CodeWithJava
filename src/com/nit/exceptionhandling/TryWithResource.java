package com.nit.exceptionhandling;

import java.io.Closeable;
import java.io.IOException;

class DatabaseResource implements AutoCloseable {
    @Override
    public void close() throws Exception {
        System.out.println("Database Resource closed!!");
    }
}

class FileResource implements Closeable {
    @Override
    public void close() throws IOException {
        System.out.println("File Resource closed!!");
    }
}

public class TryWithResource {

    public static void main(String[] args) {

        DatabaseResource dr = new DatabaseResource();
        FileResource fr = new FileResource();
        /*
         * try block responsible to close the resources even we have an exception in try
         * block
         */
        try (dr; fr) {
            int num = 10 / 0;
        } catch (Exception ignored) {

        }
    }

}
