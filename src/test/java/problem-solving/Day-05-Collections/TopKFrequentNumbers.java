package practice.problem_solving.day_05_collections;
/*
 * Q6. Top K Frequent Numbers – Tough
 *
 * Problem:
 * Print the K most frequent distinct numbers, ordered by frequency
 * descending and then number ascending. If K exceeds the distinct
 * count, print all distinct values.
 *
 * Input:
 * N; array; K
 *
 * Expected Output:
 * Numbers separated by spaces
 *
 * Test Case 1:
 * Input:
 * 8
 * 4 4 6 6 6 2 2 9
 * 2
 * Output: 6 2
 *
 * Test Case 2:
 * Input:
 * 5
 * 3 1 3 1 2
 * 5
 * Output: 1 3 2
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class TopKFrequentNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int i = 0; i < size; i++) {
            int value = sc.nextInt();
            frequencies.put(value, frequencies.getOrDefault(value, 0) + 1);
        }
        int k = sc.nextInt();

        List<Integer> values = new ArrayList<>(frequencies.keySet());
        values.sort(Comparator.<Integer>comparingInt(frequencies::get)
                .reversed().thenComparingInt(Integer::intValue));
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < Math.min(Math.max(k, 0), values.size()); i++) {
            if (output.length() > 0) {
                output.append(' ');
            }
            output.append(values.get(i));
        }
        System.out.println(output);
        sc.close();
    }
}
