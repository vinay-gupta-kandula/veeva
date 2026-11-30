package practice.problem_solving.day_07_streams_api;
/*
 * Q9. Top Three Products by Revenue – Tough
 *
 * Problem:
 * Use streams to calculate each product's revenue and print the top
 * three by revenue descending, breaking ties by product name
 * ascending. Print revenue to two decimals.
 *
 * Input:
 * N followed by product name, quantity and unit price
 *
 * Expected Output:
 * Ranked product and revenue lines
 *
 * Test Case 1:
 * Input:
 * 4
 * Pen 10 5
 * Book 2 100
 * Bag 1 300
 * Pencil 20 2
 * Output:
 * Bag 300.00
 * Book 200.00
 * Pen 50.00
 *
 * Test Case 2:
 * Input:
 * 2
 * A 2 10
 * B 1 20
 * Output:
 * A 20.00
 * B 20.00
 */

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class RevenueProduct {
    private final String name;
    private final int quantity;
    private final double unitPrice;

    RevenueProduct(String name, int quantity, double unitPrice) {
        this.name = name;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getName() {
        return name;
    }

    public double getRevenue() {
        return quantity * unitPrice;
    }
}

public class TopThreeProductsByRevenue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<RevenueProduct> products = IntStream.range(0, size)
                .mapToObj(index -> new RevenueProduct(sc.next(), sc.nextInt(), sc.nextDouble()))
                .collect(Collectors.toList());
        products.stream()
                .sorted(Comparator.comparingDouble(RevenueProduct::getRevenue).reversed()
                        .thenComparing(RevenueProduct::getName))
                .limit(3)
                .forEach(product -> System.out.printf(Locale.US, "%s %.2f%n",
                        product.getName(), product.getRevenue()));
        sc.close();
    }
}
