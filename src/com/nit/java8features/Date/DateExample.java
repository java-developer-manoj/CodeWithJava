package com.nit.java8features.Date;

import java.time.*;

public class DateExample {

    public static void main(String[] args) {

        LocalDate today = LocalDate.now();
        LocalDate future = today.plusDays(10);

        System.out.println("Today: " + today);
        System.out.println("Future: " + future);

        Period p = Period.between(today, future);
        System.out.println("Difference: " + p.getDays());

        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current DateTime: " + now);


        final LocalTime currentTime = LocalTime.now();
        System.out.println("CurrentTime :"+currentTime);

        final ZonedDateTime zoneDateTime = ZonedDateTime.now();
        System.out.println("ZonedDateTime :"+zoneDateTime);

    }
}
