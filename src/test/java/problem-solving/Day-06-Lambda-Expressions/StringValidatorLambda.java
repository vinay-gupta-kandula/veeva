package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q7. Lambda-Based String Validator – Moderate
 *
 * Problem:
 * Define a functional interface StringTest with test(String). Use a
 * lambda to check that a string contains at least one uppercase letter
 * and at least one digit.
 *
 * Input:
 * One string
 *
 * Expected Output:
 * Valid or Invalid
 *
 * Test Case 1:
 * Input: Java8
 * Output: Valid
 *
 * Test Case 2:
 * Input: javaonly
 * Output: Invalid
 */

import java.util.Scanner;

interface StringTest {
    boolean test(String value);
}

public class StringValidatorLambda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String value = sc.next();
        StringTest validator = text -> {
            boolean hasUppercase = text.chars().anyMatch(Character::isUpperCase);
            boolean hasDigit = text.chars().anyMatch(Character::isDigit);
            return hasUppercase && hasDigit;
        };
        System.out.println(validator.test(value) ? "Valid" : "Invalid");
        sc.close();
    }
}
