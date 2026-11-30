package practice.problem_solving.day_02_classes;
/*
 * Q3. Bank Account Class – Moderate
 *
 * Problem:
 * Create a BankAccount class with private account number and balance.
 * Implement deposit and withdraw methods. Reject non-positive deposits,
 * withdrawals greater than balance, and non-positive withdrawals with
 * the message Invalid Transaction.
 *
 * Process Q operations and print the balance after each accepted
 * operation.
 *
 * Input:
 * Initial balance; Q; operations D amount or W amount
 *
 * Expected Output:
 * Balance after each accepted transaction; Invalid Transaction for
 * rejected operations.
 *
 * Test Case 1:
 * Input:
 * 1000
 * 3
 * D 500
 * W 200
 * W 2000
 *
 * Output:
 * 1500.00
 * 1300.00
 * Invalid Transaction
 *
 * Test Case 2:
 * Input:
 * 0
 * 2
 * D 100
 * W 0
 *
 * Output:
 * 100.00
 * Invalid Transaction
 */

import java.util.Locale;
import java.util.Scanner;

class BankAccount {
    private final String accountNumber;
    private double balance;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }
}

public class BankAccountTransactions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initialBalance = sc.nextDouble();
        int operationCount = sc.nextInt();
        BankAccount account = new BankAccount("", initialBalance);

        for (int i = 0; i < operationCount; i++) {
            String operation = sc.next();
            double amount = sc.nextDouble();
            boolean accepted;
            if (operation.equals("D")) {
                accepted = account.deposit(amount);
            } else if (operation.equals("W")) {
                accepted = account.withdraw(amount);
            } else {
                accepted = false;
            }

            if (accepted) {
                System.out.printf(Locale.US, "%.2f%n", account.getBalance());
            } else {
                System.out.println("Invalid Transaction");
            }
        }
        sc.close();
    }
}
