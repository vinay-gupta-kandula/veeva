package practice.problem_solving.day_08_java_io;
/*
 * Q10. Safe File Update with Backup – Easy
 *
 * Problem:
 * Read a source file path and replacement text. If the source exists,
 * copy its original content to a sibling file named original-name.bak,
 * then overwrite the source. If it does not exist, print File Not
 * Found.
 *
 * Input:
 * File path; replacement text
 *
 * Expected Output:
 * Updated with Backup or File Not Found
 *
 * Test Case 1:
 * Input: notes.txt; Updated notes (notes.txt exists)
 * Output: Updated with Backup
 *
 * Test Case 2:
 * Input: absent.txt; New text
 * Output: File Not Found
 */

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class SafeFileUpdateWithBackup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = sc.nextLine();
        String replacement = sc.nextLine();
        Path source = Paths.get(fileName);
        if (!Files.exists(source)) {
            System.out.println("File Not Found");
            sc.close();
            return;
        }

        Path backup = source.resolveSibling(source.getFileName().toString() + ".bak");
        Path temporary = null;
        try {
            Files.copy(source, backup, StandardCopyOption.REPLACE_EXISTING);
            temporary = Files.createTempFile(source.toAbsolutePath().getParent(),
                    source.getFileName().toString(), ".tmp");
            Files.write(temporary, replacement.getBytes(StandardCharsets.UTF_8));
            Files.move(temporary, source, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Updated with Backup");
        } catch (IOException exception) {
            System.out.println("File Error");
        } finally {
            if (temporary != null) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (IOException exception) {
                    System.err.println("Unable to remove temporary update file: "
                            + exception.getMessage());
                }
            }
        }
        sc.close();
    }
}
