package practice.problem_solving.day_04_exception_handling;
/*
 * Q4. Withdraw with InsufficientFundsException – Moderate
 *
 * Problem:
 * Create a custom InsufficientFundsException. Reject a withdrawal
 * greater than the current balance by throwing the exception.
 *
 * Input:
 * Balance and withdrawal amount
 *
 * Expected Output:
 * Remaining balance or Insufficient funds
 *
 * Test Case 1:
 * Input: 5000 1200
 * Output: 3800.00
 *
 * Test Case 2:
 * Input: 1000 1500
 * Output: Insufficient funds
 */

import java.util.Locale;
import java.util.Scanner;

class InsufficientFundsException extends Exception {
    InsufficientFundsException() {
        super("Insufficient funds");
    }
}

public class WithdrawWithInsufficientFundsException {
    private static double withdraw(double balance, double amount)
            throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException();
        }
        return balance - amount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = sc.nextDouble();
        double amount = sc.nextDouble();
        try {
            System.out.printf(Locale.US, "%.2f%n", withdraw(balance, amount));
        } catch (InsufficientFundsException exception) {
            System.out.println(exception.getMessage());
        }
        sc.close();
    }
}
