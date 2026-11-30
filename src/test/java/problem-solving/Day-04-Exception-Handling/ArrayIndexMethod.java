package practice.problem_solving.day_04_exception_handling;
/*
 * Q10. Method Declares Multiple Exceptions – Moderate
 *
 * Problem:
 * Create a method that accepts an array and an index and returns the
 * value at that index. Declare the relevant exception using throws and
 * handle invalid index in the caller. Also handle an empty array.
 *
 * Input:
 * N; N integers; index
 *
 * Expected Output:
 * Selected value or Invalid index/Empty array
 *
 * Test Case 1:
 * Input:
 * 3
 * 4 8 12
 * 1
 * Output: 8
 *
 * Test Case 2:
 * Input:
 * 0
 * 0
 * Output: Empty array
 */

import java.util.Scanner;

public class ArrayIndexMethod {
    private static int getValue(int[] values, int index)
            throws ArrayIndexOutOfBoundsException {
        return values[index];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] values = new int[size];
        for (int i = 0; i < size; i++) {
            values[i] = sc.nextInt();
        }
        int index = sc.nextInt();

        if (values.length == 0) {
            System.out.println("Empty array");
        } else {
            try {
                System.out.println(getValue(values, index));
            } catch (ArrayIndexOutOfBoundsException exception) {
                System.out.println("Invalid index");
            }
        }
        sc.close();
    }
}
