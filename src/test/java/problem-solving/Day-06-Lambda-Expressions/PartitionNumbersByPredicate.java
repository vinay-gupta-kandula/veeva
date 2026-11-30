package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q9. Partition Numbers by Predicate – Tough
 *
 * Problem:
 * Read N integers and use a Predicate<Integer> lambda to partition
 * values into prime and non-prime groups. Print each group ascending.
 * Numbers below 2 are non-prime.
 *
 * Input:
 * N followed by N integers
 *
 * Expected Output:
 * Two sorted lines: primes, then non-primes; print None for an empty
 * group
 *
 * Test Case 1:
 * Input: 7 1 2 3 4 5 8 9
 * Output:
 * 2 3 5
 * 1 4 8 9
 *
 * Test Case 2:
 * Input: 4 -1 0 1 10
 * Output:
 * None
 * -1 0 1 10
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

public class PartitionNumbersByPredicate {
    private static boolean isPrime(int value) {
        if (value < 2) {
            return false;
        }
        for (int divisor = 2; divisor <= value / divisor; divisor++) {
            if (value % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    private static String format(List<Integer> values) {
        if (values.isEmpty()) {
            return "None";
        }
        StringBuilder output = new StringBuilder();
        for (int value : values) {
            if (output.length() > 0) {
                output.append(' ');
            }
            output.append(value);
        }
        return output.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Integer> primes = new ArrayList<>();
        List<Integer> nonPrimes = new ArrayList<>();
        Predicate<Integer> primeTest = PartitionNumbersByPredicate::isPrime;
        for (int i = 0; i < size; i++) {
            int value = sc.nextInt();
            (primeTest.test(value) ? primes : nonPrimes).add(value);
        }
        Collections.sort(primes);
        Collections.sort(nonPrimes);
        System.out.println(format(primes));
        System.out.println(format(nonPrimes));
        sc.close();
    }
}
