package practice.problem_solving.day_08_java_io;
/*
 * Q6. File-Based Inventory CRUD – Tough
 *
 * Problem:
 * Maintain id,name,quantity records in a text file. Support ADD,
 * UPDATE, DELETE and SEARCH. Reject duplicate IDs on ADD and missing
 * IDs on UPDATE/DELETE/SEARCH. Rewrite safely after changes.
 *
 * Input:
 * File path; Q operations; operation records
 *
 * Expected Output:
 * Added, Updated, Deleted, id,name,quantity, Duplicate ID or Not Found
 *
 * Test Case 1:
 * Initial file:
 * P1,Pen,10
 * P2,Book,5
 * Operations:
 * 4
 * SEARCH P1
 * UPDATE P2 8
 * DELETE P1
 * ADD P3 Pencil 4
 * Output:
 * P1,Pen,10
 * Updated
 * Deleted
 * Added
 *
 * Test Case 2:
 * Initial file:
 * P1,Pen,10
 * Operations:
 * 2
 * ADD P1 Book 2
 * SEARCH P9
 * Output:
 * Duplicate ID
 * Not Found
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

class InventoryRecord {
    private final String id;
    private final String name;
    private final int quantity;

    InventoryRecord(String id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public String toCsv() {
        return id + "," + name + "," + quantity;
    }

    public InventoryRecord withQuantity(int updatedQuantity) {
        return new InventoryRecord(id, name, updatedQuantity);
    }
}

public class FileBasedInventoryCrud {
    private static TreeMap<String, InventoryRecord> readInventory(Path file)
            throws IOException {
        TreeMap<String, InventoryRecord> inventory = new TreeMap<>();
        if (!Files.exists(file)) {
            return inventory;
        }
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",", -1);
                if (fields.length != 3) {
                    throw new IOException("Malformed inventory record");
                }
                inventory.put(fields[0], new InventoryRecord(
                        fields[0], fields[1], Integer.parseInt(fields[2])));
            }
        } catch (NumberFormatException exception) {
            throw new IOException("Malformed inventory quantity", exception);
        }
        return inventory;
    }

    private static void writeInventorySafely(Path file,
                                             Map<String, InventoryRecord> inventory)
            throws IOException {
        Path absoluteFile = file.toAbsolutePath();
        Path parent = absoluteFile.getParent();
        Path temporaryFile = Files.createTempFile(parent,
                absoluteFile.getFileName().toString(), ".tmp");
        try {
            try (BufferedWriter writer = Files.newBufferedWriter(
                    temporaryFile, StandardCharsets.UTF_8)) {
                for (InventoryRecord record : inventory.values()) {
                    writer.write(record.toCsv());
                    writer.newLine();
                }
            }
            try {
                Files.move(temporaryFile, absoluteFile,
                        StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException exception) {
                Files.move(temporaryFile, absoluteFile, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporaryFile);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Path file = Paths.get(sc.nextLine());
        TreeMap<String, InventoryRecord> inventory;
        try {
            inventory = readInventory(file);
        } catch (IOException exception) {
            System.out.println("File Error");
            sc.close();
            return;
        }

        int operationCount = sc.nextInt();
        for (int i = 0; i < operationCount; i++) {
            String operation = sc.next();
            String id = sc.next();
            String result;
            TreeMap<String, InventoryRecord> updated = new TreeMap<>(inventory);

            if (operation.equals("ADD")) {
                String name = sc.next();
                int quantity = sc.nextInt();
                if (inventory.containsKey(id)) {
                    System.out.println("Duplicate ID");
                    continue;
                }
                updated.put(id, new InventoryRecord(id, name, quantity));
                result = "Added";
            } else if (operation.equals("UPDATE")) {
                int quantity = sc.nextInt();
                InventoryRecord existing = inventory.get(id);
                if (existing == null) {
                    System.out.println("Not Found");
                    continue;
                }
                updated.put(id, existing.withQuantity(quantity));
                result = "Updated";
            } else if (operation.equals("DELETE")) {
                if (!inventory.containsKey(id)) {
                    System.out.println("Not Found");
                    continue;
                }
                updated.remove(id);
                result = "Deleted";
            } else if (operation.equals("SEARCH")) {
                InventoryRecord existing = inventory.get(id);
                System.out.println(existing == null ? "Not Found" : existing.toCsv());
                continue;
            } else {
                System.out.println("Invalid Operation");
                continue;
            }

            try {
                writeInventorySafely(file, updated);
                inventory = updated;
                System.out.println(result);
            } catch (IOException exception) {
                System.out.println("File Error");
            }
        }
        sc.close();
    }
}
