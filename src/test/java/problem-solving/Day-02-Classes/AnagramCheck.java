package practice.problem_solving.day_02_classes;
/*
 * Q8. Anagram Check – Moderate
 *
 * Problem:
 * Read two strings and determine whether they are anagrams. Ignore
 * spaces and letter case. Consider all remaining characters, including
 * digits.
 *
 * Input:
 * Two lines of text
 *
 * Expected Output:
 * Yes or No
 *
 * Test Case 1:
 * Input:
 * Dormitory
 * Dirty room
 *
 * Output:
 * Yes
 *
 * Test Case 2:
 * Input:
 * hello
 * world
 *
 * Output:
 * No
 */

import java.util.Arrays;
import java.util.Scanner;

public class AnagramCheck {
    private static String normalize(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (!Character.isWhitespace(character)) {
                result.append(Character.toLowerCase(character));
            }
        }
        char[] characters = result.toString().toCharArray();
        Arrays.sort(characters);
        return new String(characters);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String first = sc.nextLine();
        String second = sc.nextLine();
        System.out.println(normalize(first).equals(normalize(second)) ? "Yes" : "No");
        sc.close();
    }
}
