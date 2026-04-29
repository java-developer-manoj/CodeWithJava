package com.nit.java8features.strem_practice_2025;

import java.util.List;

public class StringLengthCheck {

    public static void main(String[] args) {

        List<String> stringLength = List.of("abc", "xyz", "pqr");

        boolean allMatch = stringLength.stream().allMatch(s ->
                s.length() == stringLength.get(0).length());
        System.out.println(allMatch);
    }
}
