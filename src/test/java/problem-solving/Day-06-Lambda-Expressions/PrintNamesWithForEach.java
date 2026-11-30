package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q1. Print Names Using forEach – Easy
 *
 * Problem:
 * Read N names into a List and use forEach with a lambda to print each
 * name on a separate line, prefixed with its 1-based position.
 *
 * Input:
 * N followed by N names
 *
 * Expected Output:
 * Numbered names
 *
 * Test Case 1:
 * Input: 3 Ravi Anu Sam
 * Output:
 * 1. Ravi
 * 2. Anu
 * 3. Sam
 *
 * Test Case 2:
 * Input: 1 Maya
 * Output: 1. Maya
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

public class PrintNamesWithForEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<String> names = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            names.add(sc.next());
        }

        AtomicInteger position = new AtomicInteger(1);
        names.forEach(name -> System.out.println(position.getAndIncrement() + ". " + name));
        sc.close();
    }
}
