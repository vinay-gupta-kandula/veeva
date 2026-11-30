package practice.problem_solving.day_04_exception_handling;
/*
 * Q2. Validate Age with Custom Exception – Moderate
 *
 * Problem:
 * Create an InvalidAgeException. Throw it when age is below 18 or
 * above 100. Catch it and print Invalid age; otherwise print Eligible.
 *
 * Input:
 * Age
 *
 * Expected Output:
 * Eligible or Invalid age
 *
 * Test Case 1:
 * Input: 22
 * Output: Eligible
 *
 * Test Case 2:
 * Input: 15
 * Output: Invalid age
 */

import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException() {
        super("Invalid age");
    }
}

public class ValidateAge {
    private static void validate(int age) throws InvalidAgeException {
        if (age < 18 || age > 100) {
            throw new InvalidAgeException();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try {
            validate(age);
            System.out.println("Eligible");
        } catch (InvalidAgeException exception) {
            System.out.println(exception.getMessage());
        }
        sc.close();
    }
}
