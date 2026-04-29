package com.nit.java8features.strem_practice_2025;

import java.util.Stack;

public class BracesModel {

    public static boolean isValid(String s) {

        final char[] charArray = s.toCharArray();
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < charArray.length; i++) {
            if (charArray[i] == '{' || charArray[i] == '(' || charArray[i] == '[') {
                stack.push(charArray[i]);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                if (stack.peek() == '{' && charArray[i] == '}' || stack.peek() == '('
                        && charArray[i] == ')' || stack.peek() == '[' && charArray[i] == ']') {
                    stack.pop();
                } else {
                    return false;
                }
            }

        }
        return stack.isEmpty();

    }

    public static void main(String[] args) {
        String s = "{{[()]}}";
        boolean res = isValid(s);
        System.out.println(res);
    }
}
