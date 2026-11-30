package practice.problem_solving.day_02_classes;
/*
 * Q5. Constructor and this Keyword – Product – Easy
 *
 * Problem:
 * Create a Product class with productId, name and price. Use a
 * parameterized constructor and this to distinguish instance variables
 * from parameters. Do not allow a negative price.
 *
 * Input:
 * Product ID, name, price
 *
 * Expected Output:
 * Product details or Invalid Price
 *
 * Test Case 1:
 * Input:
 * P101 Mouse 499.5
 *
 * Output:
 * P101 Mouse 499.50
 *
 * Test Case 2:
 * Input:
 * P102 Keyboard -20
 *
 * Output:
 * Invalid Price
 */

import java.util.Locale;
import java.util.Scanner;

class Product {
    private final String productId;
    private final String name;
    private final double price;

    Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public void displayDetails() {
        System.out.printf(Locale.US, "%s %s %.2f%n", productId, name, price);
    }
}

public class ProductDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String productId = sc.next();
        String name = sc.next();
        double price = sc.nextDouble();

        if (price < 0) {
            System.out.println("Invalid Price");
        } else {
            Product product = new Product(productId, name, price);
            product.displayDetails();
        }
        sc.close();
    }
}
