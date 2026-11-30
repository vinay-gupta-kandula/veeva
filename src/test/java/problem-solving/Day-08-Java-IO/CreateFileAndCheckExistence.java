package practice.problem_solving.day_08_java_io;
/*
 * Q1. Create File and Check Existence – Easy
 *
 * Problem:
 * Read a file path and use File to create the file if it does not
 * exist. Print Created, Already Exists, or Unable to Create.
 *
 * Input:
 * File path
 *
 * Expected Output:
 * Status message
 *
 * Test Case 1:
 * Input: notes.txt (file absent)
 * Output: Created
 *
 * Test Case 2:
 * Input: notes.txt (file already present)
 * Output: Already Exists
 */

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class CreateFileAndCheckExistence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        File file = new File(sc.nextLine());
        try {
            System.out.println(file.createNewFile() ? "Created" : "Already Exists");
        } catch (IOException exception) {
            System.out.println("Unable to Create");
        }
        sc.close();
    }
}
