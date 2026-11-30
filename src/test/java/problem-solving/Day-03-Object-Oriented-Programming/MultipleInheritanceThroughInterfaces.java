package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q6. Multiple Inheritance Through Interfaces – Easy
 *
 * Problem:
 * Create interfaces Printable and Scannable. A MultiFunctionPrinter
 * implements both and provides printDocument() and scanDocument().
 * Read two document names and invoke methods through interface
 * references.
 *
 * Input:
 * Two document names
 *
 * Expected Output:
 * Two operation messages
 *
 * Test Case 1:
 * Input:
 * Report Invoice
 *
 * Output:
 * Printing Report
 * Scanning Invoice
 *
 * Test Case 2:
 * Input:
 * Notes ID
 *
 * Output:
 * Printing Notes
 * Scanning ID
 */

import java.util.Scanner;

interface Printable {
    void printDocument(String documentName);
}

interface Scannable {
    void scanDocument(String documentName);
}

class MultiFunctionPrinter implements Printable, Scannable {
    @Override
    public void printDocument(String documentName) {
        System.out.println("Printing " + documentName);
    }

    @Override
    public void scanDocument(String documentName) {
        System.out.println("Scanning " + documentName);
    }
}

public class MultipleInheritanceThroughInterfaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String printName = sc.next();
        String scanName = sc.next();
        MultiFunctionPrinter printer = new MultiFunctionPrinter();
        Printable printable = printer;
        Scannable scannable = printer;
        printable.printDocument(printName);
        scannable.scanDocument(scanName);
        sc.close();
    }
}
