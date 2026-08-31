package com.gla.Strings.Level1;
import java.util.Scanner;

class IllegalArgumentDemo {
    static void generateException(String text) {
        int start = 5;
        int end = 2;

        System.out.println(text.substring(start, end));
    }

    static void handleException(String text) {
        int start = 5;
        int end = 2;

        try {
            System.out.println(text.substring(start, end));
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException handled.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        handleException(text);
    }
}