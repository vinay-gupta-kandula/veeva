package practice.problem_solving.day_02_classes;
/*
 * Q9. Immutable String Builder – Easy
 *
 * Problem:
 * Read a sentence and a word. Replace every occurrence of the word
 * with its uppercase form using StringBuilder or appropriate String
 * methods. Matching is case-sensitive.
 *
 * Input:
 * Sentence; target word
 *
 * Expected Output:
 * Modified sentence
 *
 * Test Case 1:
 * Input:
 * java is fun and java is popular
 * java
 *
 * Output:
 * JAVA is fun and JAVA is popular
 *
 * Test Case 2:
 * Input:
 * I like Python
 * java
 *
 * Output:
 * I like Python
 */

import java.util.Scanner;

public class ImmutableStringBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        String word = sc.nextLine();
        if (!word.isEmpty()) {
            sentence = sentence.replace(word, word.toUpperCase());
        }
        System.out.println(sentence);
        sc.close();
    }
}
