package Strings;

import java.util.Arrays;

public class Anagams {
    public static void main(String[] args) {
        String s1 = "fried", s2 = "fired";
        char[] a1 = s1.toCharArray(), a2 = s2.toCharArray();

        Arrays.sort(a1);
        Arrays.sort(a2);
        System.out.println(Arrays.equals(a1, a2));
    }
}
