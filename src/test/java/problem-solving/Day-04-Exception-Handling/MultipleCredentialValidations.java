package practice.problem_solving.day_04_exception_handling;
/*
 * Q6. Multiple Validation Exceptions – Tough
 *
 * Problem:
 * Read a username and password. Check in order: username length is at
 * least 5, password length is at least 8, and password contains a
 * digit. Report only the first validation failure.
 *
 * Input:
 * Username and password
 *
 * Expected Output:
 * Valid Credentials or the first validation error
 *
 * Test Case 1:
 * Input: satish Pass1234
 * Output: Valid Credentials
 *
 * Test Case 2:
 * Input: ram abc
 * Output: Username too short
 */

import java.util.Scanner;

class UsernameTooShortException extends Exception {
    UsernameTooShortException() {
        super("Username too short");
    }
}

class PasswordTooShortException extends Exception {
    PasswordTooShortException() {
        super("Password too short");
    }
}

class WeakPasswordException extends Exception {
    WeakPasswordException() {
        super("Weak password");
    }
}

public class MultipleCredentialValidations {
    private static void validate(String username, String password)
            throws UsernameTooShortException, PasswordTooShortException,
            WeakPasswordException {
        if (username.length() < 5) {
            throw new UsernameTooShortException();
        }
        if (password.length() < 8) {
            throw new PasswordTooShortException();
        }
        if (!password.matches(".*\\d.*")) {
            throw new WeakPasswordException();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String username = sc.next();
        String password = sc.next();
        try {
            validate(username, password);
            System.out.println("Valid Credentials");
        } catch (UsernameTooShortException | PasswordTooShortException
                 | WeakPasswordException exception) {
            System.out.println(exception.getMessage());
        }
        sc.close();
    }
}
