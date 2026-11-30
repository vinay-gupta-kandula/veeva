package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q5. Interface-Based Payment – Moderate
 *
 * Problem:
 * Define a Payment interface with pay(amount). Implement CardPayment
 * and UpiPayment. Card payment adds a processing fee of 2%; UPI has no
 * fee. Invoke pay through an interface reference.
 *
 * Input:
 * Payment type C or U and amount
 *
 * Expected Output:
 * Total charged to two decimals
 *
 * Test Case 1:
 * Input:
 * C 1000
 *
 * Output:
 * 1020.00
 *
 * Test Case 2:
 * Input:
 * U 750
 *
 * Output:
 * 750.00
 */

import java.util.Locale;
import java.util.Scanner;

interface Payment {
    double pay(double amount);
}

class CardPayment implements Payment {
    @Override
    public double pay(double amount) {
        return amount * 1.02;
    }
}

class UpiPayment implements Payment {
    @Override
    public double pay(double amount) {
        return amount;
    }
}

public class InterfaceBasedPayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        double amount = sc.nextDouble();
        Payment payment = type.equals("C") ? new CardPayment() : new UpiPayment();
        System.out.printf(Locale.US, "%.2f%n", payment.pay(amount));
        sc.close();
    }
}
