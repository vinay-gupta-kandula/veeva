package practice.problem_solving.day_02_classes;
/*
 * Q6. Run-Length Encoding – Tough
 *
 * Problem:
 * Compress a string by replacing each consecutive run with the
 * character followed by its count. Omit a count of 1 unless that
 * character repeats. If the compressed string is not shorter, print
 * the original string.
 *
 * Input:
 * One string containing letters only
 *
 * Expected Output:
 * Compressed string or original string, whichever is shorter
 *
 * Test Case 1:
 * Input:
 * aaabbc
 *
 * Output:
 * a3b2c
 *
 * Test Case 2:
 * Input:
 * abc
 *
 * Output:
 * abc
 */

import java.util.Scanner;

public class RunLengthEncoding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        StringBuilder compressed = new StringBuilder();

        for (int start = 0; start < input.length();) {
            int end = start + 1;
            while (end < input.length() && input.charAt(end) == input.charAt(start)) {
                end++;
            }
            int count = end - start;
            compressed.append(input.charAt(start));
            if (count > 1) {
                compressed.append(count);
            }
            start = end;
        }

        String result = compressed.length() < input.length()
                ? compressed.toString() : input;
        System.out.println(result);
        sc.close();
    }
}
