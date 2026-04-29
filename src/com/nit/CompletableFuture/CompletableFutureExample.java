package com.nit.CompletableFuture;


import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import static java.lang.Thread.sleep;

class UserService {

    public CompletableFuture<String> getUser(int id) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "User-" + id;
        });
    }
}

class OrderService {

    public CompletableFuture<String> getOrders(int id) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                sleep(1500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Orders for User-" + id;
        });
    }
}

class PaymentService {

    public CompletableFuture<String> getPayments(int id) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                sleep(1200);
            } catch (InterruptedException e) {

            }
            return "Payments for User-" + id;
        });
    }
}

public class CompletableFutureExample {

    public static void main(String[] args) {

        UserService userService = new UserService();
        OrderService orderService = new OrderService();
        PaymentService paymentService = new PaymentService();

        int userId = 101;

        // Independent async calls
        CompletableFuture<String> userFuture =
                userService.getUser(userId);

        CompletableFuture<String> orderFuture =
                orderService.getOrders(userId);

        CompletableFuture<String> paymentFuture =
                paymentService.getPayments(userId);

        // Combine all results
        CompletableFuture<Void> allFutures =
                CompletableFuture.allOf(userFuture, orderFuture, paymentFuture);

        allFutures.join();  // wait for all

        List<String> result = Arrays.asList(
                userFuture.join(),
                orderFuture.join(),
                paymentFuture.join()
        );

        System.out.println("Dashboard Data:");
        result.forEach(System.out::println);
    }

}
