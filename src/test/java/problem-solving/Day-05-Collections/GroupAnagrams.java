package practice.problem_solving.day_05_collections;
/*
 * Q9. Group Anagrams – Tough
 *
 * Problem:
 * Group words that are anagrams, treating letters as lowercase for
 * grouping while preserving original spelling. Sort words within each
 * group alphabetically and order groups by their first word.
 *
 * Input:
 * N followed by N words
 *
 * Expected Output:
 * Deterministically ordered anagram groups, one per line
 *
 * Test Case 1:
 * Input: 6 cat act dog tac god tea
 * Output:
 * act cat tac
 * dog god
 * tea
 *
 * Test Case 2:
 * Input: 3 Listen silent enlist
 * Output: Listen enlist silent
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class GroupAnagrams {
    private static String signature(String word) {
        char[] characters = word.toLowerCase(java.util.Locale.ROOT).toCharArray();
        Arrays.sort(characters);
        return new String(characters);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        Map<String, List<String>> groupsBySignature = new HashMap<>();
        for (int i = 0; i < size; i++) {
            String word = sc.next();
            groupsBySignature.computeIfAbsent(signature(word), key -> new ArrayList<>())
                    .add(word);
        }

        List<List<String>> groups = new ArrayList<>(groupsBySignature.values());
        for (List<String> group : groups) {
            group.sort(String::compareTo);
        }
        groups.sort((first, second) -> first.get(0).compareTo(second.get(0)));

        for (List<String> group : groups) {
            System.out.println(String.join(" ", group));
        }
        sc.close();
    }
}
