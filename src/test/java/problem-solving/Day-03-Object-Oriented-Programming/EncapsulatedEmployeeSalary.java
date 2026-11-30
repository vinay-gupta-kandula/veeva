package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q1. Encapsulated Employee Salary – Easy
 *
 * Problem:
 * Create an Employee class with private employeeId, name and salary.
 * Provide getters and a setter that accepts only non-negative salary.
 * Read the details, update salary, and print the final salary. If the
 * update is invalid, retain the old salary.
 *
 * Input:
 * ID, name, initial salary, new salary
 *
 * Expected Output:
 * Final salary or Invalid Salary followed by unchanged salary
 *
 * Test Case 1:
 * Input:
 * 10 Meena 30000 35000
 *
 * Output:
 * 35000.00
 *
 * Test Case 2:
 * Input:
 * 11 Arun 28000 -500
 *
 * Output:
 * Invalid Salary
 * 28000.00
 */

import java.util.Locale;
import java.util.Scanner;

class Employee {
    private final int employeeId;
    private final String name;
    private double salary;

    Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSalary(double salary) {
        if (salary < 0) {
            return false;
        }
        this.salary = salary;
        return true;
    }
}

public class EncapsulatedEmployeeSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int employeeId = sc.nextInt();
        String name = sc.next();
        double initialSalary = sc.nextDouble();
        double newSalary = sc.nextDouble();
        Employee employee = new Employee(employeeId, name, initialSalary);

        if (!employee.setSalary(newSalary)) {
            System.out.println("Invalid Salary");
        }
        System.out.printf(Locale.US, "%.2f%n", employee.getSalary());
        sc.close();
    }
}
