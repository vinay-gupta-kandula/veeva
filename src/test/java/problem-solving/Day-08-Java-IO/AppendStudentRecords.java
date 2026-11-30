package practice.problem_solving.day_08_java_io;
/*
 * Q4. Append Student Records – Moderate
 *
 * Problem:
 * Read a file path and N student records. Append each record as
 * rollNumber,name using BufferedWriter without overwriting existing
 * content.
 *
 * Input:
 * File path; N; N roll-number/name records
 *
 * Expected Output:
 * Records Appended or File Error
 *
 * Test Case 1:
 * Input:
 * students.txt
 * 2
 * 101 Ravi
 * 102 Anu
 * Output: Records Appended
 *
 * Test Case 2:
 * Input: /invalid-folder/students.txt; 1; 103 Sam
 * Output: File Error
 */

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Scanner;

public class AppendStudentRecords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.nextLine();
        int size = sc.nextInt();
        StringBuilder records = new StringBuilder();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                records.append(System.lineSeparator());
            }
            records.append(sc.nextInt()).append(',').append(sc.next());
        }

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(path),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            if (records.length() > 0) {
                if (needsLineSeparator(Paths.get(path))) {
                    writer.newLine();
                }
                writer.write(records.toString());
                writer.newLine();
            }
            System.out.println("Records Appended");
        } catch (IOException exception) {
            System.out.println("File Error");
        }
        sc.close();
    }

    private static boolean needsLineSeparator(java.nio.file.Path path) throws IOException {
        if (Files.size(path) == 0) {
            return false;
        }
        try (RandomAccessFile file = new RandomAccessFile(path.toFile(), "r")) {
            file.seek(file.length() - 1);
            int lastCharacter = file.read();
            return lastCharacter != '\n' && lastCharacter != '\r';
        }
    }
}
