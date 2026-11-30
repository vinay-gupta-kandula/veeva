package practice.problem_solving.day_04_exception_handling;
/*
 * Q3. Array Access Guard – Easy
 *
 * Problem:
 * Read N, an array of N integers and an index. Print the element at
 * that index. Handle an invalid index with
 * ArrayIndexOutOfBoundsException and print Index out of range.
 *
 * Input:
 * N; array; index
 *
 * Expected Output:
 * Element or Index out of range
 *
 * Test Case 1:
 * Input:
 * 4
 * 10 20 30 40
 * 2
 * Output: 30
 *
 * Test Case 2:
 * Input:
 * 3
 * 5 6 7
 * 5
 * Output: Index out of range
 */

import java.util.Scanner;

public class ArrayAccessGuard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = sc.nextInt();
        }
        int index = sc.nextInt();
        try {
            System.out.println(values[index]);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Index out of range");
        }
        sc.close();
    }
}
