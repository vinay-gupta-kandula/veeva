package practice.problem_solving.day_05_collections;
/*
 * Q2. Word Frequency Counter – Moderate
 *
 * Problem:
 * Read a line, convert words to lowercase, remove punctuation at word
 * boundaries and count words. Print distinct words alphabetically as
 * word=count.
 *
 * Input:
 * One line of text
 *
 * Expected Output:
 * word=count lines in alphabetical order
 *
 * Test Case 1:
 * Input: Java is fun, Java is powerful.
 * Output:
 * fun=1
 * is=2
 * java=2
 * powerful=1
 *
 * Test Case 2:
 * Input: Hi hi HI!
 * Output: hi=3
 */

import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class WordFrequencyCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().toLowerCase(Locale.ROOT);
        Map<String, Integer> frequencies = new TreeMap<>();

        for (String token : line.split("\\s+")) {
            String word = token.replaceAll("^[\\p{Punct}]+|[\\p{Punct}]+$", "");
            if (!word.isEmpty()) {
                frequencies.put(word, frequencies.getOrDefault(word, 0) + 1);
            }
        }

        for (Map.Entry<String, Integer> entry : frequencies.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }
        sc.close();
    }
}
