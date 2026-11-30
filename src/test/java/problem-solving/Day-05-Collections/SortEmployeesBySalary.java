package practice.problem_solving.day_05_collections;
/*
 * Q3. Sort Employees by Salary – Moderate
 *
 * Problem:
 * Read N employees and sort by salary ascending; for tied salaries,
 * sort by name alphabetically.
 *
 * Input:
 * N followed by employee ID, name and salary records
 *
 * Expected Output:
 * Sorted employee records with salary to two decimals
 *
 * Test Case 1:
 * Input:
 * 3
 * 1 Ravi 50000
 * 2 Anu 40000
 * 3 Balu 40000
 * Output:
 * 2 Anu 40000.00
 * 3 Balu 40000.00
 * 1 Ravi 50000.00
 *
 * Test Case 2:
 * Input:
 * 2
 * 4 Zed 20000
 * 5 Amy 20000
 * Output:
 * 5 Amy 20000.00
 * 4 Zed 20000.00
 */

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

class SalaryEmployee {
    private final int id;
    private final String name;
    private final double salary;

    SalaryEmployee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class SortEmployeesBySalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<SalaryEmployee> employees = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            employees.add(new SalaryEmployee(sc.nextInt(), sc.next(), sc.nextDouble()));
        }

        employees.sort(Comparator.comparingDouble(SalaryEmployee::getSalary)
                .thenComparing(SalaryEmployee::getName));
        for (SalaryEmployee employee : employees) {
            System.out.printf(Locale.US, "%d %s %.2f%n",
                    employee.getId(), employee.getName(), employee.getSalary());
        }
        sc.close();
    }
}
