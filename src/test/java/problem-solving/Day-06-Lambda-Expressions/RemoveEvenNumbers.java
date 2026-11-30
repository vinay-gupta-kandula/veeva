package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q2. Remove Even Numbers Using removeIf – Easy
 *
 * Problem:
 * Read N integers into an ArrayList. Use removeIf with a lambda to
 * remove even values. Print remaining values in original order, or
 * None if empty.
 *
 * Input:
 * N followed by N integers
 *
 * Expected Output:
 * Remaining odd values or None
 *
 * Test Case 1:
 * Input: 6 1 2 3 4 5 6
 * Output: 1 3 5
 *
 * Test Case 2:
 * Input: 3 2 4 6
 * Output: None
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class RemoveEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Integer> values = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            values.add(sc.nextInt());
        }
        values.removeIf(value -> value % 2 == 0);
        System.out.println(values.isEmpty()
                ? "None"
                : values.stream().map(String::valueOf).collect(Collectors.joining(" ")));
        sc.close();
    }
}
