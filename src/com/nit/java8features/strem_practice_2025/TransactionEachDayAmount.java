package com.nit.java8features.strem_practice_2025;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


class Transaction {
    String date;
    Double amount;

    public Transaction(String date, Double amount) {
        this.date = date;
        this.amount = amount;
    }

    public Double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }
}

public class TransactionEachDayAmount {
    public static void main(String[] args) {

        List<Transaction> transactionList = List.of(
                new Transaction("2026-02-10", 10000.0),
                new Transaction("2026-02-10", 2000.0),
                new Transaction("2026-02-11", 6000.0),
                 new Transaction("2026-02-12", 7000.0),
                new Transaction("2026-02-12", 9000.0),
                new Transaction("2026-02-11", 6000.0));

        final Map<String, Double> collect = transactionList.stream().collect(Collectors.groupingBy(Transaction::getDate, Collectors.summingDouble(Transaction::getAmount)));
        System.out.println(collect);

    }


}
