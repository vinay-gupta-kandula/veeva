package practice.problem_solving.day_08_java_io;
/*
 * Q7. Merge Two Text Files – Moderate
 *
 * Problem:
 * Read two source file paths and a destination path. Copy the first
 * file followed by the second, inserting a newline between files when
 * needed. If either source is missing, do not modify the destination.
 *
 * Input:
 * Two source paths and one destination path
 *
 * Expected Output:
 * Merge Completed or Source File Not Found
 *
 * Test Case 1:
 * Input: a.txt b.txt destination.txt (contents Alpha and Beta)
 * Output: Merge Completed
 * Destination:
 * Alpha
 * Beta
 *
 * Test Case 2:
 * Input: a.txt missing.txt destination.txt
 * Output: Source File Not Found
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class MergeTwoTextFiles {
    private static void appendFile(Path source, BufferedWriter writer, boolean addSeparator)
            throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(source)) {
            if (addSeparator) {
                writer.newLine();
            }
            char[] buffer = new char[4096];
            int count;
            while ((count = reader.read(buffer)) != -1) {
                writer.write(buffer, 0, count);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Path first = Paths.get(sc.next());
        Path second = Paths.get(sc.next());
        Path destination = Paths.get(sc.next());
        Path temporary = null;
        try {
            if (!Files.exists(first) || !Files.exists(second)) {
                System.out.println("Source File Not Found");
                sc.close();
                return;
            }
            temporary = Files.createTempFile(destination.toAbsolutePath().getParent(),
                    destination.getFileName().toString(), ".tmp");
            try (BufferedWriter writer = Files.newBufferedWriter(temporary)) {
                appendFile(first, writer, false);
                boolean separatorNeeded = Files.size(first) > 0
                        && Files.size(second) > 0 && !endsWithLineBreak(first);
                appendFile(second, writer, separatorNeeded);
            }
            Files.move(temporary, destination, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Merge Completed");
        } catch (FileNotFoundException exception) {
            System.out.println("Source File Not Found");
        } catch (IOException exception) {
            System.out.println("File Error");
        } finally {
            if (temporary != null) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (IOException exception) {
                    System.err.println("Unable to remove temporary merge file: "
                            + exception.getMessage());
                }
            }
        }
        sc.close();
    }

    private static boolean endsWithLineBreak(Path filePath) throws IOException {
        try (RandomAccessFile file = new RandomAccessFile(filePath.toFile(), "r")) {
            file.seek(file.length() - 1);
            int lastCharacter = file.read();
            return lastCharacter == '\n' || lastCharacter == '\r';
        }
    }
}
