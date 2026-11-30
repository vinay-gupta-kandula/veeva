package practice.problem_solving.day_04_exception_handling;
/*
 * Q9. Nested Exception Handling for Transfer – Tough
 *
 * Problem:
 * Transfer money between two accounts. Validate positive amount,
 * sufficient source balance and non-negative balances. If validation
 * fails, neither balance may change.
 *
 * Input:
 * Source balance, destination balance, transfer amount
 *
 * Expected Output:
 * Updated balances or an error
 *
 * Test Case 1:
 * Input: 1000 500 300
 * Output:
 * Source: 700.00
 * Destination: 800.00
 *
 * Test Case 2:
 * Input: 100 500 200
 * Output: Insufficient funds
 */

import java.util.Locale;
import java.util.Scanner;

class InvalidAmountException extends Exception {
    InvalidAmountException() {
        super("Invalid amount");
    }
}

class TransferInsufficientFundsException extends Exception {
    TransferInsufficientFundsException() {
        super("Insufficient funds");
    }
}

public class BankTransferValidation {
    private static double[] transfer(double source, double destination,
                                     double amount)
            throws InvalidAmountException, TransferInsufficientFundsException {
        if (source < 0 || destination < 0 || amount <= 0) {
            throw new InvalidAmountException();
        }
        if (amount > source) {
            throw new TransferInsufficientFundsException();
        }
        return new double[] {source - amount, destination + amount};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double source = sc.nextDouble();
        double destination = sc.nextDouble();
        double amount = sc.nextDouble();
        try {
            double[] balances = transfer(source, destination, amount);
            System.out.printf(Locale.US, "Source: %.2f%n", balances[0]);
            System.out.printf(Locale.US, "Destination: %.2f%n", balances[1]);
        } catch (InvalidAmountException | TransferInsufficientFundsException exception) {
            System.out.println(exception.getMessage());
        }
        sc.close();
    }
}
