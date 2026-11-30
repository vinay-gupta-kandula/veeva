package practice.problem_solving.day_04_exception_handling;
/*
 * Q8. Checked Exception – File Name Validation – Easy
 *
 * Problem:
 * Write validateFileName(String) declaring
 * InvalidFileNameException. Reject blank names and names containing /
 * or backslash.
 *
 * Input:
 * One line file name
 *
 * Expected Output:
 * Valid File Name or Invalid File Name
 *
 * Test Case 1:
 * Input: report.txt
 * Output: Valid File Name
 *
 * Test Case 2:
 * Input: docs/report.txt
 * Output: Invalid File Name
 */

import java.util.Scanner;

class InvalidFileNameException extends Exception {
    InvalidFileNameException() {
        super("Invalid File Name");
    }
}

public class FileNameValidation {
    private static void validateFileName(String fileName)
            throws InvalidFileNameException {
        if (fileName.trim().isEmpty()
                || fileName.contains("/") || fileName.contains("\\")) {
            throw new InvalidFileNameException();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = sc.nextLine();
        try {
            validateFileName(fileName);
            System.out.println("Valid File Name");
        } catch (InvalidFileNameException exception) {
            System.out.println(exception.getMessage());
        }
        sc.close();
    }
}
