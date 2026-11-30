package practice.problem_solving.day_05_collections;
/*
 * Q8. Merge Two Sorted Lists – Easy
 *
 * Problem:
 * Read two already sorted integer lists and merge them into one sorted
 * list. Preserve duplicates and do not sort the combined list.
 *
 * Input:
 * N; first list; M; second list
 *
 * Expected Output:
 * Merged sorted sequence
 *
 * Test Case 1:
 * Input:
 * 4
 * 1 3 5 7
 * 3
 * 2 3 8
 * Output: 1 2 3 3 5 7 8
 *
 * Test Case 2:
 * Input:
 * 0
 * 3
 * -2 0 4
 * Output: -2 0 4
 */

import java.util.Scanner;

public class MergeTwoSortedLists {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int firstSize = sc.nextInt();
        int[] first = new int[firstSize];
        for (int i = 0; i < firstSize; i++) {
            first[i] = sc.nextInt();
        }
        int secondSize = sc.nextInt();
        int[] second = new int[secondSize];
        for (int i = 0; i < secondSize; i++) {
            second[i] = sc.nextInt();
        }

        StringBuilder output = new StringBuilder();
        int firstIndex = 0;
        int secondIndex = 0;
        while (firstIndex < firstSize && secondIndex < secondSize) {
            if (first[firstIndex] <= second[secondIndex]) {
                append(output, first[firstIndex++]);
            } else {
                append(output, second[secondIndex++]);
            }
        }
        while (firstIndex < firstSize) {
            append(output, first[firstIndex++]);
        }
        while (secondIndex < secondSize) {
            append(output, second[secondIndex++]);
        }
        System.out.println(output);
        sc.close();
    }

    private static void append(StringBuilder output, int value) {
        if (output.length() > 0) {
            output.append(' ');
        }
        output.append(value);
    }
}
