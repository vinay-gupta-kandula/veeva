package practice.problem_solving.day_05_collections;
/*
 * Q1. Remove Duplicate Names – Easy
 *
 * Problem:
 * Read N names and store them in a LinkedHashSet. Print unique names in
 * their first-occurrence order. Matching is case-sensitive.
 *
 * Input:
 * N followed by N names
 *
 * Expected Output:
 * Unique names separated by spaces
 *
 * Test Case 1:
 * Input: 6 Ravi Anu Ravi Sam anu Anu
 * Output: Ravi Anu Sam anu
 *
 * Test Case 2:
 * Input: 4 A A A A
 * Output: A
 */

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDuplicateNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        Set<String> names = new LinkedHashSet<>();
        for (int i = 0; i < size; i++) {
            names.add(sc.next());
        }
        System.out.println(String.join(" ", names));
        sc.close();
    }
}
