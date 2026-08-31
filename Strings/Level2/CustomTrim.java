package com.gla.Strings.Level2;

import java.util.Scanner;

public class CustomTrim {

    public static int[] findTrimIndexes(String str) {

        int start = 0;
        int end = str.length() - 1;

        // Remove leading spaces
        while (start <= end && str.charAt(start) == ' ') {
            start++;
        }

        // Remove trailing spaces
        while (end >= start && str.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    public static String substring(String str, int start, int end) {

        String result = "";

        for (int i = start; i <= end; i++) {
            result += str.charAt(i);
        }

        return result;
    }

    public static boolean compareStrings(String str1, String str2) {

        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {

            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string with spaces: ");
        String str = sc.nextLine();

        int[] indexes = findTrimIndexes(str);

        String customTrim = substring(
                str,
                indexes[0],
                indexes[1]
        );

        String builtInTrim = str.trim();

        System.out.println("Custom Trim: [" + customTrim + "]");
        System.out.println("Built-in Trim: [" + builtInTrim + "]");

        boolean result = compareStrings(customTrim, builtInTrim);

        System.out.println("Both results are same: " + result);

        sc.close();
    }
}
