package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q4. Custom Functional Interface – Power – Moderate
 *
 * Problem:
 * Create a functional interface Calculator with compute(int a, int b).
 * Implement a lambda that calculates a to the power b for non-negative
 * b. Assume the result fits in a 64-bit integer.
 *
 * Input:
 * Two integers a and b
 *
 * Expected Output:
 * a raised to b
 *
 * Test Case 1:
 * Input: 2 5
 * Output: 32
 *
 * Test Case 2:
 * Input: 7 0
 * Output: 1
 */

import java.util.Scanner;

interface PowerCalculator {
    long compute(int base, int exponent);
}

public class PowerWithFunctionalInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int exponent = sc.nextInt();
        PowerCalculator calculator = (number, power) -> {
            long result = 1;
            for (int i = 0; i < power; i++) {
                result *= number;
            }
            return result;
        };
        System.out.println(calculator.compute(base, exponent));
        sc.close();
    }
}
