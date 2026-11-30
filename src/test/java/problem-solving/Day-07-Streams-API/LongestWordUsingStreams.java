package practice.problem_solving.day_07_streams_api;
/*
 * Q4. Longest Word Using Streams – Moderate
 *
 * Problem:
 * Use streams to find the longest word in a sentence. Ignore
 * punctuation at the beginning and end of each word. If lengths tie,
 * print the alphabetically first word.
 *
 * Input:
 * One line sentence
 *
 * Expected Output:
 * Longest word
 *
 * Test Case 1:
 * Input: Java streams simplify data processing!
 * Output: processing
 *
 * Test Case 2:
 * Input: cat dog ant
 * Output: ant
 */

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.Scanner;

public class LongestWordUsingStreams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        Optional<String> longest = Arrays.stream(sentence.split("\\s+"))
                .map(word -> word.replaceAll("^[\\p{Punct}]+|[\\p{Punct}]+$", ""))
                .filter(word -> !word.isEmpty())
                .max(Comparator.comparingInt(String::length)
                        .thenComparing(Comparator.reverseOrder()));
        System.out.println(longest.orElse(""));
        sc.close();
    }
}
