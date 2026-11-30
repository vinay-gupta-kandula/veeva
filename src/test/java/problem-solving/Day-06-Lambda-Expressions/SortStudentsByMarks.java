package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q6. Sort Students by Multiple Conditions – Tough
 *
 * Problem:
 * Read students with name and marks. Use a lambda Comparator to sort
 * by marks descending, then name ascending for ties.
 *
 * Input:
 * N followed by name and marks
 *
 * Expected Output:
 * Sorted student records
 *
 * Test Case 1:
 * Input:
 * 4
 * Ravi 80
 * Anu 95
 * Balu 80
 * Maya 95
 * Output:
 * Anu 95
 * Maya 95
 * Balu 80
 * Ravi 80
 *
 * Test Case 2:
 * Input: 2 Zed 70 Amy 70
 * Output:
 * Amy 70
 * Zed 70
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class LambdaStudent {
    private final String name;
    private final int marks;

    LambdaStudent(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }
}

public class SortStudentsByMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<LambdaStudent> students = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            students.add(new LambdaStudent(sc.next(), sc.nextInt()));
        }
        students.sort((first, second) -> {
            int markOrder = Integer.compare(second.getMarks(), first.getMarks());
            return markOrder != 0 ? markOrder : first.getName().compareTo(second.getName());
        });

        for (LambdaStudent student : students) {
            System.out.println(student.getName() + " " + student.getMarks());
        }
        sc.close();
    }
}
