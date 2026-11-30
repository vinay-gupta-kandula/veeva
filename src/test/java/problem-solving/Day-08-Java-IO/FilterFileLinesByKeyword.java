package practice.problem_solving.day_08_java_io;
/*
 * Q9. Filter File Lines by Keyword – Moderate
 *
 * Problem:
 * Read an input file, output file and keyword. Copy only lines
 * containing the keyword, case-insensitively, preserving original line
 * text. Print Filter Completed or File Error.
 *
 * Input:
 * Input path; output path; keyword
 *
 * Expected Output:
 * Status message
 *
 * Test Case 1:
 * Input file:
 * Java programming
 * Python programming
 * Advanced Java
 * Keyword: java
 * Output: Filter Completed
 *
 * Test Case 2:
 * Input: absent.txt out.txt java
 * Output: File Error
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.Locale;

public class FilterFileLinesByKeyword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputPath = sc.next();
        String outputPath = sc.next();
        String keyword = sc.next().toLowerCase(Locale.ROOT);

        try (BufferedReader reader = Files.newBufferedReader(
                     Paths.get(inputPath), StandardCharsets.UTF_8);
             BufferedWriter writer = Files.newBufferedWriter(
                     Paths.get(outputPath), StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.toLowerCase(Locale.ROOT).contains(keyword)) {
                    writer.write(line);
                    writer.newLine();
                }
            }
            System.out.println("Filter Completed");
        } catch (IOException exception) {
            System.out.println("File Error");
        }
        sc.close();
    }
}
