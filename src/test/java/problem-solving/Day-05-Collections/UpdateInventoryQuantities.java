package practice.problem_solving.day_05_collections;
/*
 * Q7. Update Inventory Quantities – Moderate
 *
 * Problem:
 * Store product quantities in a HashMap. Apply signed updates to
 * existing products; create an absent product only for a positive
 * change. Ignore updates that would make quantity negative. Print
 * final inventory alphabetically.
 *
 * Input:
 * N product/quantity pairs; Q updates
 *
 * Expected Output:
 * Product and quantity lines alphabetically
 *
 * Test Case 1:
 * Input:
 * 2
 * Pen 10
 * Book 5
 * 3
 * Pen -3
 * Book -8
 * Pencil 4
 * Output:
 * Book 5
 * Pen 7
 * Pencil 4
 *
 * Test Case 2:
 * Input:
 * 1
 * Eraser 2
 * 1
 * Eraser -2
 * Output: Eraser 0
 */

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class UpdateInventoryQuantities {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        Map<String, Integer> inventory = new HashMap<>();
        for (int i = 0; i < size; i++) {
            inventory.put(sc.next(), sc.nextInt());
        }

        int updateCount = sc.nextInt();
        for (int i = 0; i < updateCount; i++) {
            String product = sc.next();
            int change = sc.nextInt();
            Integer current = inventory.get(product);
            if (current == null) {
                if (change > 0) {
                    inventory.put(product, change);
                }
            } else if ((long) current + change >= 0) {
                inventory.put(product, current + change);
            }
        }

        for (Map.Entry<String, Integer> entry : new TreeMap<>(inventory).entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
        sc.close();
    }
}
