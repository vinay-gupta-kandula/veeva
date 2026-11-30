package practice.problem_solving.day_07_streams_api;
/*
 * Q6. Group Transactions by Category – Tough
 *
 * Problem:
 * Use streams and groupingBy to calculate the total amount per
 * transaction category. Print categories alphabetically and totals to
 * two decimals.
 *
 * Input:
 * N followed by category and amount pairs
 *
 * Expected Output:
 * Category and total lines
 *
 * Test Case 1:
 * Input:
 * 4
 * Food 100
 * Travel 500
 * Food 50
 * Travel 200
 * Output:
 * Food 150.00
 * Travel 700.00
 *
 * Test Case 2:
 * Input: 2 Books 0 Books 25
 * Output: Books 25.00
 */

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class CategoryTransaction {
    private final String category;
    private final double amount;

    CategoryTransaction(String category, double amount) {
        this.category = category;
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }
}

public class GroupTransactionsByCategory {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<CategoryTransaction> transactions = IntStream.range(0, size)
                .mapToObj(index -> new CategoryTransaction(sc.next(), sc.nextDouble()))
                .collect(Collectors.toList());
        Map<String, Double> totals = transactions.stream().collect(
                Collectors.groupingBy(CategoryTransaction::getCategory,
                        TreeMap::new,
                        Collectors.summingDouble(CategoryTransaction::getAmount)));

        for (Map.Entry<String, Double> entry : totals.entrySet()) {
            System.out.printf(Locale.US, "%s %.2f%n", entry.getKey(), entry.getValue());
        }
        sc.close();
    }
}
