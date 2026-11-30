package practice.problem_solving.day_02_classes;
/*
 * Q10. Longest Substring Without Repeating Characters – Tough
 *
 * Problem:
 * Given a string, find the length of the longest contiguous substring
 * containing no repeated characters. Treat uppercase and lowercase as
 * different. Target O(N) time.
 *
 * Input:
 * One string
 *
 * Expected Output:
 * Length of longest valid substring
 *
 * Test Case 1:
 * Input:
 * abcabcbb
 *
 * Output:
 * 3
 *
 * Test Case 2:
 * Input:
 * pwwkew
 *
 * Output:
 * 3
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestSubstringWithoutRepeatingCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        Map<Character, Integer> lastSeen = new HashMap<>();
        int windowStart = 0;
        int longest = 0;

        for (int i = 0; i < input.length(); i++) {
            char character = input.charAt(i);
            Integer previousIndex = lastSeen.get(character);
            if (previousIndex != null && previousIndex >= windowStart) {
                windowStart = previousIndex + 1;
            }
            lastSeen.put(character, i);
            longest = Math.max(longest, i - windowStart + 1);
        }

        System.out.println(longest);
        sc.close();
    }
}
