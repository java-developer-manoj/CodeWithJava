package com.nit.recursion;

public class Skip {
    public static void main(String[] args) {
        final StringBuilder result = skip("bac", 'a', 0);
        System.out.println(result);
        skip1("", "abadhddkakan");

        final String result1 = skipApple("", "abcdappleabda");
        System.out.println(result1);

    }

    private static StringBuilder skip(String str, char target, int index) {

        StringBuilder result = new StringBuilder();
        if (index == str.length()) {
            return result;
        }
        if (str.charAt(index) != target) {
            result.append(str.charAt(index));
        }
        result.append(skip(str, target, index + 1));
        return result;
    }


    static void skip1(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        if (ch == 'a') {
            skip1(p, up.substring(1));
        } else {
            skip1(p + ch, up.substring(1));
        }
    }


    static String skipApple(String result, String up) {
        if (up.isEmpty()) {
            return result;
        }

        if (up.startsWith("apple")) {
            return skipApple(result, up.substring("apple".length()));
        } else {
            return skipApple(result + up.charAt(0), up.substring(1));
        }
    }

}
