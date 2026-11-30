package practice.problem_solving.day_07_streams_api;
/*
 * Q5. Sum of Squares of Odd Numbers – Easy
 *
 * Problem:
 * Use a stream to filter odd numbers, square them and calculate their
 * sum. Print 0 when there are no odd numbers.
 *
 * Input:
 * N followed by N integers
 *
 * Expected Output:
 * Sum of squares
 *
 * Test Case 1:
 * Input: 5 1 2 3 4 5
 * Output: 35
 *
 * Test Case 2:
 * Input: 3 2 4 6
 * Output: 0
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SumSquaresOfOddNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Integer> values = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            values.add(sc.nextInt());
        }
        long sum = values.stream().filter(value -> value % 2 != 0)
                .mapToLong(value -> (long) value * value).sum();
        System.out.println(sum);
        sc.close();
    }
}
