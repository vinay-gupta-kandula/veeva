package practice.problem_solving.day_07_streams_api;
/*
 * Q3. Employee Salary Transformation – Moderate
 *
 * Problem:
 * Use map() to increase salaries by 10%, filter updated salaries that
 * meet the specified minimum, sort ascending and collect the results.
 *
 * Input:
 * N; salaries; minimum updated salary
 *
 * Expected Output:
 * Filtered updated salaries to two decimals, or None
 *
 * Test Case 1:
 * Input:
 * 4
 * 20000 30000 40000 50000
 * 33000
 * Output: 33000.00 44000.00 55000.00
 *
 * Test Case 2:
 * Input:
 * 2
 * 10000 15000
 * 50000
 * Output: None
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.stream.Collectors;

public class EmployeeSalaryTransformation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Double> salaries = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            salaries.add(sc.nextDouble());
        }
        double minimum = sc.nextDouble();
        List<Double> updated = salaries.stream()
                .map(salary -> salary * 1.10)
                .filter(salary -> salary >= minimum)
                .sorted()
                .collect(Collectors.toList());

        if (updated.isEmpty()) {
            System.out.println("None");
        } else {
            StringBuilder output = new StringBuilder();
            for (double salary : updated) {
                if (output.length() > 0) {
                    output.append(' ');
                }
                output.append(String.format(Locale.US, "%.2f", salary));
            }
            System.out.println(output);
        }
        sc.close();
    }
}
