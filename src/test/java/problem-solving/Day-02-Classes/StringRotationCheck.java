package practice.problem_solving.day_02_classes;
/*
 * Q4. String Rotation Check – Easy
 *
 * Problem:
 * Read two strings A and B. Determine whether B is a rotation of A.
 * Strings are case-sensitive.
 *
 * Input:
 * Two strings
 *
 * Expected Output:
 * Yes or No
 *
 * Test Case 1:
 * Input:
 * waterbottle erbottlewat
 *
 * Output:
 * Yes
 *
 * Test Case 2:
 * Input:
 * abc acb
 *
 * Output:
 * No
 */

import java.util.Scanner;

public class StringRotationCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String first = sc.next();
        String second = sc.next();
        boolean isRotation = first.length() == second.length()
                && (first + first).contains(second);
        System.out.println(isRotation ? "Yes" : "No");
        sc.close();
    }
}
