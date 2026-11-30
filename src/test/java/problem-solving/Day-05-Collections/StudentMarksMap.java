package practice.problem_solving.day_05_collections;
/*
 * Q5. Student Marks Map – Easy
 *
 * Problem:
 * Store student roll numbers and marks in a TreeMap. Read N records,
 * then a roll number to search. Print the corresponding marks or
 * Not Found.
 *
 * Input:
 * N; roll-number/marks pairs; search roll number
 *
 * Expected Output:
 * Marks or Not Found
 *
 * Test Case 1:
 * Input:
 * 3
 * 103 80
 * 101 90
 * 102 75
 * 102
 * Output: 75
 *
 * Test Case 2:
 * Input:
 * 2
 * 1 88
 * 2 91
 * 5
 * Output: Not Found
 */

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class StudentMarksMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        Map<Integer, Integer> marksByRollNumber = new TreeMap<>();
        for (int i = 0; i < size; i++) {
            marksByRollNumber.put(sc.nextInt(), sc.nextInt());
        }
        int rollNumber = sc.nextInt();
        if (marksByRollNumber.containsKey(rollNumber)) {
            System.out.println(marksByRollNumber.get(rollNumber));
        } else {
            System.out.println("Not Found");
        }
        sc.close();
    }
}
