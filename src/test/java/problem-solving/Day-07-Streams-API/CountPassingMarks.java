package practice.problem_solving.day_07_streams_api;
/*
 * Q1. Count Passing Marks – Easy
 *
 * Problem:
 * Read N marks and a passing threshold. Create a stream and count marks
 * greater than or equal to the threshold.
 *
 * Input:
 * N; marks; threshold
 *
 * Expected Output:
 * Count
 *
 * Test Case 1:
 * Input:
 * 5
 * 35 60 75 20 90
 * 40
 * Output: 3
 *
 * Test Case 2:
 * Input:
 * 3
 * 10 20 30
 * 35
 * Output: 0
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CountPassingMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Integer> marks = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            marks.add(sc.nextInt());
        }
        int threshold = sc.nextInt();
        long count = marks.stream().filter(mark -> mark >= threshold).count();
        System.out.println(count);
        sc.close();
    }
}
