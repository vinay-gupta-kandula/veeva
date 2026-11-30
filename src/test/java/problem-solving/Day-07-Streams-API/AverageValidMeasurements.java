package practice.problem_solving.day_07_streams_api;
/*
 * Q10. Average of Valid Measurements – Moderate
 *
 * Problem:
 * Read N decimal sensor measurements. Ignore negative readings and
 * readings above 100. Use streams to calculate the average of valid
 * readings to two decimals. Print No Valid Data if none remain.
 *
 * Input:
 * N followed by N decimal readings
 *
 * Expected Output:
 * Average or No Valid Data
 *
 * Test Case 1:
 * Input: 5 20 30 -1 110 50
 * Output: 33.33
 *
 * Test Case 2:
 * Input: 3 -5 120 -1
 * Output: No Valid Data
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import java.util.Scanner;

public class AverageValidMeasurements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<Double> measurements = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            measurements.add(sc.nextDouble());
        }
        OptionalDouble average = measurements.stream().mapToDouble(Double::doubleValue)
                .filter(value -> value >= 0 && value <= 100).average();
        if (average.isPresent()) {
            System.out.printf(Locale.US, "%.2f%n", average.getAsDouble());
        } else {
            System.out.println("No Valid Data");
        }
        sc.close();
    }
}
