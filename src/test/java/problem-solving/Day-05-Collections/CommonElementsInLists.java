package practice.problem_solving.day_05_collections;
/*
 * Q4. Common Elements in Two Lists – Easy
 *
 * Problem:
 * Read two integer lists and print their common distinct elements in
 * ascending order. If there are none, print None.
 *
 * Input:
 * N and first list; M and second list
 *
 * Expected Output:
 * Common values or None
 *
 * Test Case 1:
 * Input:
 * 5
 * 1 2 3 4 5
 * 4
 * 3 5 7 9
 * Output: 3 5
 *
 * Test Case 2:
 * Input:
 * 2
 * 1 2
 * 2
 * 3 4
 * Output: None
 */

import java.util.Set;
import java.util.TreeSet;
import java.util.Scanner;

public class CommonElementsInLists {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int firstSize = sc.nextInt();
        Set<Integer> first = new TreeSet<>();
        for (int i = 0; i < firstSize; i++) {
            first.add(sc.nextInt());
        }

        int secondSize = sc.nextInt();
        Set<Integer> common = new TreeSet<>();
        for (int i = 0; i < secondSize; i++) {
            int value = sc.nextInt();
            if (first.contains(value)) {
                common.add(value);
            }
        }

        if (common.isEmpty()) {
            System.out.println("None");
        } else {
            StringBuilder output = new StringBuilder();
            for (int value : common) {
                if (output.length() > 0) {
                    output.append(' ');
                }
                output.append(value);
            }
            System.out.println(output);
        }
        sc.close();
    }
}
