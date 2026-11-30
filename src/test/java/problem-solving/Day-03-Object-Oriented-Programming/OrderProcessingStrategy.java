package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q9. Order Processing with Strategy Interface – Tough
 *
 * Problem:
 * Define a DiscountStrategy interface. Implement RegularDiscount (5%)
 * and PremiumDiscount (15%). Apply the selected strategy through the
 * interface and print payable amount. Reject negative amounts.
 *
 * Input:
 * Customer type R or P; order amount
 *
 * Expected Output:
 * Payable amount to two decimals, or Invalid Amount
 *
 * Test Case 1:
 * Input:
 * P 2000
 *
 * Output:
 * 1700.00
 *
 * Test Case 2:
 * Input:
 * R -100
 *
 * Output:
 * Invalid Amount
 */

import java.util.Locale;
import java.util.Scanner;

interface DiscountStrategy {
    double applyDiscount(double amount);
}

class RegularDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        return amount * 0.95;
    }
}

class PremiumDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        return amount * 0.85;
    }
}

public class OrderProcessingStrategy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        double amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Invalid Amount");
        } else {
            DiscountStrategy strategy = type.equals("P")
                    ? new PremiumDiscount() : new RegularDiscount();
            System.out.printf(Locale.US, "%.2f%n", strategy.applyDiscount(amount));
        }
        sc.close();
    }
}
