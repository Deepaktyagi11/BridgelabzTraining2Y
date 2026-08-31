package com.gla.Strings.Level2;

import java.util.Scanner;

public class SplitWords {

    public static int findLength(String str) {
        int count = 0;

        while (true) {
            try {
                str.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }

        return count;
    }

    public static String[] splitWords(String text) {

        int length = findLength(text);
        int wordCount = 1;

        // Count words
        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];

        int start = 0;
        int wordIndex = 0;

        for (int i = 0; i < length; i++) {

            if (text.charAt(i) == ' ') {
                String word = "";

                for (int j = start; j < i; j++) {
                    word += text.charAt(j);
                }

                words[wordIndex++] = word;
                start = i + 1;
            }
        }

        // Last word
        String word = "";

        for (int i = start; i < length; i++) {
            word += text.charAt(i);
        }

        words[wordIndex] = word;

        return words;
    }

    public static boolean compareArrays(String[] arr1, String[] arr2) {

        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {

            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] userWords = splitWords(text);
        String[] builtInWords = text.split(" ");

        System.out.println("\nWords using user-defined method:");

        for (String word : userWords) {
            System.out.println(word);
        }

        System.out.println("\nWords using split():");

        for (String word : builtInWords) {
            System.out.println(word);
        }

        boolean result = compareArrays(userWords, builtInWords);

        System.out.println("\nBoth results are same: " + result);

        sc.close();
    }
}