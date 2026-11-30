package practice.problem_solving.day_04_exception_handling;
/*
 * Q1. Safe Integer Division – Easy
 *
 * Problem:
 * Read two integers and divide the first by the second inside
 * try-catch. Handle division by zero and invalid numeric input.
 *
 * Input:
 * Two integer tokens
 *
 * Expected Output:
 * Quotient, Division by zero, or Invalid Input
 *
 * Test Case 1:
 * Input: 20 4
 * Output: 5
 *
 * Test Case 2:
 * Input: 10 0
 * Output: Division by zero
 */

import java.util.InputMismatchException;
import java.util.Scanner;

public class SafeIntegerDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int dividend = sc.nextInt();
            int divisor = sc.nextInt();
            System.out.println(dividend / divisor);
        } catch (ArithmeticException exception) {
            System.out.println("Division by zero");
        } catch (InputMismatchException exception) {
            System.out.println("Invalid Input");
        }
        sc.close();
    }
}
