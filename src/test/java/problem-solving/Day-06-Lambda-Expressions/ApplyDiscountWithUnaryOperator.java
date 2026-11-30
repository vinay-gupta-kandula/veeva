package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q8. Apply Discount with UnaryOperator – Easy
 *
 * Problem:
 * Read N product prices and a discount percentage. Use a
 * UnaryOperator<Double> lambda to apply the discount to each price.
 *
 * Input:
 * N; N prices; discount percentage
 *
 * Expected Output:
 * Discounted prices to two decimals
 *
 * Test Case 1:
 * Input:
 * 3
 * 100 250 80
 * 10
 * Output: 90.00 225.00 72.00
 *
 * Test Case 2:
 * Input:
 * 2
 * 50 75
 * 0
 * Output: 50.00 75.00
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.function.UnaryOperator;

public class ApplyDiscountWithUnaryOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Double> prices = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            prices.add(sc.nextDouble());
        }
        double discountPercentage = sc.nextDouble();
        UnaryOperator<Double> applyDiscount =
                price -> price * (1 - discountPercentage / 100);

        StringBuilder output = new StringBuilder();
        for (double price : prices) {
            if (output.length() > 0) {
                output.append(' ');
            }
            output.append(String.format(Locale.US, "%.2f", applyDiscount.apply(price)));
        }
        System.out.println(output);
        sc.close();
    }
}
