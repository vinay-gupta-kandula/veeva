package practice.problem_solving.day_04_exception_handling;
/*
 * Q7. Parse CSV Integer Fields – Moderate
 *
 * Problem:
 * Read one comma-separated line of integers. Parse each field and
 * calculate the sum. Malformed or empty fields produce Invalid Data.
 *
 * Input:
 * CSV line
 *
 * Expected Output:
 * Sum or Invalid Data
 *
 * Test Case 1:
 * Input: 10,20,30
 * Output: 60
 *
 * Test Case 2:
 * Input: 10,abc,30
 * Output: Invalid Data
 */

import java.util.Scanner;

public class ParseCsvIntegerFields {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        try {
            long sum = 0;
            String[] fields = line.split(",", -1);
            for (String field : fields) {
                sum += Integer.parseInt(field.trim());
            }
            System.out.println(sum);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid Data");
        }
        sc.close();
    }
}
