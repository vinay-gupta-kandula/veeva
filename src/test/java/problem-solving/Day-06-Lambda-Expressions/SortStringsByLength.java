package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q3. Sort Strings by Length – Moderate
 *
 * Problem:
 * Read N words and sort them using a lambda comparator by increasing
 * length. If lengths are equal, sort alphabetically.
 *
 * Input:
 * N followed by N words
 *
 * Expected Output:
 * Sorted words separated by spaces
 *
 * Test Case 1:
 * Input: 5 pear fig banana kiwi plum
 * Output: fig kiwi pear plum banana
 *
 * Test Case 2:
 * Input: 4 at be to an
 * Output: an at be to
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class SortStringsByLength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<String> words = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            words.add(sc.next());
        }
        words.sort((first, second) -> {
            int lengthOrder = Integer.compare(first.length(), second.length());
            return lengthOrder != 0 ? lengthOrder : first.compareTo(second);
        });
        System.out.println(words.stream().collect(Collectors.joining(" ")));
        sc.close();
    }
}
