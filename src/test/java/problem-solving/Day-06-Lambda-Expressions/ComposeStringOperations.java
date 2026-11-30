package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q10. Compose String Operations – Moderate
 *
 * Problem:
 * Read a string and use lambda expressions with Function<String,String>
 * to trim it, convert it to uppercase and replace internal runs of
 * spaces with a single hyphen.
 *
 * Input:
 * One line of text
 *
 * Expected Output:
 * Normalized uppercase hyphen-separated string
 *
 * Test Case 1:
 * Input: veeva systems java
 * Output: VEEVA-SYSTEMS-JAVA
 *
 * Test Case 2:
 * Input: Java
 * Output: JAVA
 */

import java.util.Scanner;
import java.util.Locale;
import java.util.function.Function;

public class ComposeStringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        Function<String, String> trim = text -> text.trim();
        Function<String, String> uppercase = text -> text.toUpperCase(Locale.ROOT);
        Function<String, String> hyphenate = text -> text.replaceAll("\\s+", "-");
        String result = trim.andThen(uppercase).andThen(hyphenate).apply(input);
        System.out.println(result);
        sc.close();
    }
}
