package practice.problem_solving.day_08_java_io;
/*
 * Q2. Count Lines, Words and Characters – Moderate
 *
 * Problem:
 * Read a text file using BufferedReader. Count lines,
 * whitespace-separated words and characters, excluding line
 * terminators. Print File Not Found for a missing file.
 *
 * Input:
 * File path; file contents supplied in the test setup
 *
 * Expected Output:
 * Lines, Words and Characters counts, or File Not Found
 *
 * Test Case 1:
 * File contents:
 * Java is fun
 * Learn daily
 * Output:
 * Lines: 2
 * Words: 5
 * Characters: 22
 *
 * Test Case 2:
 * Input: missing.txt
 * Output: File Not Found
 */

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class CountLinesWordsAndCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.nextLine();
        int lines = 0;
        int words = 0;
        int characters = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines++;
                characters += line.length();
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    words += trimmed.split("\\s+").length;
                }
            }
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);
        } catch (FileNotFoundException exception) {
            System.out.println("File Not Found");
        } catch (IOException exception) {
            System.out.println("File Error");
        }
        sc.close();
    }
}
