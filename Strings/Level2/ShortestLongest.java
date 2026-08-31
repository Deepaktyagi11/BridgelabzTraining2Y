package com.gla.Strings.Level2;
import java.util.Scanner;

public class ShortestLongest {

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

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];

        int start = 0;
        int index = 0;

        for (int i = 0; i < length; i++) {

            if (text.charAt(i) == ' ') {

                String word = "";

                for (int j = start; j < i; j++) {
                    word += text.charAt(j);
                }

                words[index++] = word;
                start = i + 1;
            }
        }

        String word = "";

        for (int i = start; i < length; i++) {
            word += text.charAt(i);
        }

        words[index] = word;

        return words;
    }

    public static String[][] getWordLength(String[] words) {

        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {

            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }

        return result;
    }

    public static int[] findShortestLongest(String[][] data) {

        int shortest = Integer.MAX_VALUE;
        int longest = Integer.MIN_VALUE;

        int shortestIndex = 0;
        int longestIndex = 0;

        for (int i = 0; i < data.length; i++) {

            int length = Integer.parseInt(data[i][1]);

            if (length < shortest) {
                shortest = length;
                shortestIndex = i;
            }

            if (length > longest) {
                longest = length;
                longestIndex = i;
            }
        }

        return new int[]{shortestIndex, longestIndex};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String text = sc.nextLine();

        String[] words = splitWords(text);

        String[][] data = getWordLength(words);

        int[] result = findShortestLongest(data);

        System.out.println("Shortest word: " + data[result[0]][0]);
        System.out.println("Length: " + data[result[0]][1]);

        System.out.println("\nLongest word: " + data[result[1]][0]);
        System.out.println("Length: " + data[result[1]][1]);

        sc.close();
    }
}
