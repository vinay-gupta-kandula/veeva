package practice.problem_solving.day_08_java_io;
/*
 * Q5. Search a Word in a File – Easy
 *
 * Problem:
 * Read a file path and search word. Count case-insensitive whole-word
 * occurrences. Print the count or File Not Found.
 *
 * Input:
 * File path; search word
 *
 * Expected Output:
 * Occurrence count or File Not Found
 *
 * Test Case 1:
 * File contents:
 * Java is fun. Java is powerful.
 * I learn java.
 * Search word: java
 * Output: 3
 *
 * Test Case 2:
 * Input: missing.txt; data
 * Output: File Not Found
 */

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchWordInFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.next();
        String word = sc.next();
        Pattern pattern = Pattern.compile(
                "(?iu)(?<![\\p{L}\\p{N}_])" + Pattern.quote(word) + "(?![\\p{L}\\p{N}_])");
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                while (matcher.find()) {
                    count++;
                }
            }
            System.out.println(count);
        } catch (FileNotFoundException exception) {
            System.out.println("File Not Found");
        } catch (IOException exception) {
            System.out.println("File Error");
        }
        sc.close();
    }
}
