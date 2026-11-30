package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q10. Access-Controlled Wallet – Moderate
 *
 * Problem:
 * Create a Wallet class with private balance and public deposit(),
 * withdraw() and getBalance() methods. Deposits and withdrawals must
 * be positive; withdrawal cannot exceed balance.
 *
 * Process operations and print the balance after each operation or the
 * appropriate error message.
 *
 * Input:
 * Initial balance; Q; D/W amount operations
 *
 * Expected Output:
 * Updated balance or Invalid Amount/Insufficient Balance
 *
 * Test Case 1:
 * Input:
 * 500
 * 3
 * D 200
 * W 100
 * W 1000
 *
 * Output:
 * 700.00
 * 600.00
 * Insufficient Balance
 *
 * Test Case 2:
 * Input:
 * 100
 * 2
 * D -5
 * W 50
 *
 * Output:
 * Invalid Amount
 * 50.00
 */

import java.util.Locale;
import java.util.Scanner;

class Wallet {
    private double balance;

    Wallet(double balance) {
        this.balance = balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public int withdraw(double amount) {
        if (amount <= 0) {
            return 0;
        }
        if (amount > balance) {
            return -1;
        }
        balance -= amount;
        return 1;
    }

    public double getBalance() {
        return balance;
    }
}

public class AccessControlledWallet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initialBalance = sc.nextDouble();
        int operationCount = sc.nextInt();
        Wallet wallet = new Wallet(initialBalance);

        for (int i = 0; i < operationCount; i++) {
            String operation = sc.next();
            double amount = sc.nextDouble();
            if (operation.equals("D")) {
                if (!wallet.deposit(amount)) {
                    System.out.println("Invalid Amount");
                    continue;
                }
            } else if (operation.equals("W")) {
                int result = wallet.withdraw(amount);
                if (result == 0) {
                    System.out.println("Invalid Amount");
                    continue;
                }
                if (result < 0) {
                    System.out.println("Insufficient Balance");
                    continue;
                }
            } else {
                System.out.println("Invalid Amount");
                continue;
            }
            System.out.printf(Locale.US, "%.2f%n", wallet.getBalance());
        }
        sc.close();
    }
}
