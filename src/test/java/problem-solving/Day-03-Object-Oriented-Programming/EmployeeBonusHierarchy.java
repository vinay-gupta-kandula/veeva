package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q4. Employee Bonus Hierarchy – Moderate
 *
 * Problem:
 * Create a base Employee class and Manager and Developer subclasses.
 * Override calculateBonus(): Manager receives 20% of salary; Developer
 * receives 15%. Use a base-class reference to call the overridden
 * method.
 *
 * Input:
 * Employee type M or D, name, salary
 *
 * Expected Output:
 * Name and bonus to two decimals
 *
 * Test Case 1:
 * Input:
 * M Ravi 50000
 *
 * Output:
 * Ravi
 * 10000.00
 *
 * Test Case 2:
 * Input:
 * D Anu 40000
 *
 * Output:
 * Anu
 * 6000.00
 */

import java.util.Locale;
import java.util.Scanner;

abstract class BonusEmployee {
    protected final String name;
    protected final double salary;

    BonusEmployee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public abstract double calculateBonus();
}

class Manager extends BonusEmployee {
    Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return salary * 0.20;
    }
}

class Developer extends BonusEmployee {
    Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return salary * 0.15;
    }
}

public class EmployeeBonusHierarchy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        String name = sc.next();
        double salary = sc.nextDouble();
        BonusEmployee employee = type.equals("M")
                ? new Manager(name, salary)
                : new Developer(name, salary);
        System.out.println(name);
        System.out.printf(Locale.US, "%.2f%n", employee.calculateBonus());
        sc.close();
    }
}
