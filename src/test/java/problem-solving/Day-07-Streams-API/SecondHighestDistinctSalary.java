package practice.problem_solving.day_07_streams_api;
/*
 * Q7. Find Second Highest Distinct Salary – Moderate
 *
 * Problem:
 * Use streams to find the second-highest distinct salary. Print None if
 * fewer than two distinct salaries exist.
 *
 * Input:
 * N followed by N salaries
 *
 * Expected Output:
 * Second-highest distinct salary or None
 *
 * Test Case 1:
 * Input: 6 30000 50000 40000 50000 20000 40000
 * Output: 40000
 *
 * Test Case 2:
 * Input: 3 10000 10000 10000
 * Output: None
 */

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.Scanner;

public class SecondHighestDistinctSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Double> salaries = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            salaries.add(sc.nextDouble());
        }
        OptionalDouble secondHighest = salaries.stream().mapToDouble(Double::doubleValue)
                .distinct().boxed().sorted((first, second) -> Double.compare(second, first))
                .skip(1).mapToDouble(Double::doubleValue).findFirst();
        if (secondHighest.isPresent()) {
            System.out.println(BigDecimal.valueOf(secondHighest.getAsDouble())
                    .stripTrailingZeros().toPlainString());
        } else {
            System.out.println("None");
        }
        sc.close();
    }
}
