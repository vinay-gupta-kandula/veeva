package practice.problem_solving.day_08_java_io;
/*
 * Q3. Copy Text File – Easy
 *
 * Problem:
 * Read source and destination paths. Copy the source file with
 * BufferedReader and BufferedWriter, preserving line breaks. If the
 * source does not exist, print Source File Not Found.
 *
 * Input:
 * Source path and destination path
 *
 * Expected Output:
 * Copy Completed or Source File Not Found
 *
 * Test Case 1:
 * Input: source.txt destination.txt (source has two lines)
 * Output: Copy Completed
 *
 * Test Case 2:
 * Input: absent.txt copy.txt
 * Output: Source File Not Found
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class CopyTextFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String source = sc.next();
        String destination = sc.next();
        if (!Files.exists(Paths.get(source))) {
            System.out.println("Source File Not Found");
            sc.close();
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(source));
             BufferedWriter writer = new BufferedWriter(new FileWriter(destination))) {
            char[] buffer = new char[4096];
            int count;
            while ((count = reader.read(buffer)) != -1) {
                writer.write(buffer, 0, count);
            }
            System.out.println("Copy Completed");
        } catch (IOException exception) {
            System.out.println("Copy Failed");
        }
        sc.close();
    }
}
