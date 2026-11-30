package practice.problem_solving.day_07_streams_api;
/*
 * Q2. Distinct Sorted Numbers – Easy
 *
 * Problem:
 * Read N integers. Use a stream to remove duplicates and print the
 * distinct values in ascending order.
 *
 * Input:
 * N followed by N integers
 *
 * Expected Output:
 * Distinct sorted values or None
 *
 * Test Case 1:
 * Input: 7 4 2 4 1 2 5 1
 * Output: 1 2 4 5
 *
 * Test Case 2:
 * Input: 4 8 8 8 8
 * Output: 8
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class DistinctSortedNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Integer> values = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            values.add(sc.nextInt());
        }
        String output = values.stream().distinct().sorted()
                .map(String::valueOf).collect(Collectors.joining(" "));
        System.out.println(output.isEmpty() ? "None" : output);
        sc.close();
    }
}
