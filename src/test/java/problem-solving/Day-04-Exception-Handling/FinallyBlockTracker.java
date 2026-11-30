package practice.problem_solving.day_04_exception_handling;
/*
 * Q5. Finally Block Execution Tracker – Easy
 *
 * Problem:
 * Read an integer. Attempt to parse it and print Parsed value if
 * successful or Invalid number if parsing fails. In all cases print
 * Cleanup completed from finally.
 *
 * Input:
 * One token
 *
 * Expected Output:
 * Result message followed by Cleanup completed
 *
 * Test Case 1:
 * Input: 125
 * Output:
 * Parsed value: 125
 * Cleanup completed
 *
 * Test Case 2:
 * Input: abc
 * Output:
 * Invalid number
 * Cleanup completed
 */

import java.util.Scanner;

public class FinallyBlockTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        try {
            int value = Integer.parseInt(input);
            System.out.println("Parsed value: " + value);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Cleanup completed");
        }
        sc.close();
    }
}
