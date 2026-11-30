package practice.problem_solving.day_02_classes;
/*
 * Q7. Debug the Discount Logic – Moderate
 *
 * Problem:
 * A shop gives 10% discount when purchase amount is at least 5000 and
 * 5% when it is at least 2000; otherwise there is no discount.
 * Implement a method that returns the final amount and handle
 * boundaries correctly.
 *
 * Input:
 * Purchase amount
 *
 * Expected Output:
 * Final amount to two decimals
 *
 * Test Case 1:
 * Input:
 * 5000
 *
 * Output:
 * 4500.00
 *
 * Test Case 2:
 * Input:
 * 1999
 *
 * Output:
 * 1999.00
 */

import java.util.Locale;
import java.util.Scanner;

public class DiscountCalculator {
    private static double calculateFinalAmount(double amount) {
        if (amount >= 5000) {
            return amount * 0.90;
        }
        if (amount >= 2000) {
            return amount * 0.95;
        }
        return amount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        System.out.printf(Locale.US, "%.2f%n", calculateFinalAmount(amount));
        sc.close();
    }
}
