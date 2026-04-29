package com.nit.recursion;

import java.util.ArrayList;

public class SubSet {
    public static void main(String[] args) {
        subSet("", "abc");
        subSetList("", "abc");
    }

    private static void subSet(String process, String unprocess) {
        if (unprocess.isEmpty()) {
            System.out.println(process);
            return;
        }
        char c = unprocess.charAt(0);
        subSet(process + c, unprocess.substring(1));
        subSet(process, unprocess.substring(1));
    }


    private static ArrayList<String> subSetList(String process, String unprocess) {
        if (unprocess.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(process);
            return list;
        }
        char c = unprocess.charAt(0);
        ArrayList<String> left = subSetList(process + c, unprocess.substring(1));
        ArrayList<String> right = subSetList(process, unprocess.substring(1));
        left.addAll(right);
        return left;
    }
}
