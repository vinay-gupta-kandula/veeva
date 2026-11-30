package practice.problem_solving.day_07_streams_api;
/*
 * Q8. Convert Names to Initials – Easy
 *
 * Problem:
 * Read N full names, one per line. Use streams to convert each name
 * into uppercase initials followed by periods. Ignore extra spaces.
 *
 * Input:
 * N followed by N full-name lines
 *
 * Expected Output:
 * Initials, one per line
 *
 * Test Case 1:
 * Input:
 * 2
 * Ravi Kumar
 * Anu Devi Rao
 * Output:
 * R.K.
 * A.D.R.
 *
 * Test Case 2:
 * Input:
 * 1
 * sai
 * Output: S.
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ConvertNamesToInitials {
    private static String initials(String fullName) {
        String trimmed = fullName.trim();
        if (trimmed.isEmpty()) {
            return "";
        }
        return java.util.Arrays.stream(trimmed.split("\\s+"))
                .map(name -> Character.toUpperCase(name.charAt(0)) + ".")
                .collect(Collectors.joining());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = Integer.parseInt(sc.nextLine().trim());
        List<String> names = IntStream.range(0, size)
                .mapToObj(index -> sc.nextLine())
                .collect(Collectors.toList());
        names.stream().map(ConvertNamesToInitials::initials).forEach(System.out::println);
        sc.close();
    }
}
