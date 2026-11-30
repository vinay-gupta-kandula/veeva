package practice.problem_solving.day_06_lambda_expressions;
/*
 * Q5. Filter Employees with Lambda – Easy
 *
 * Problem:
 * Read N employees and a salary threshold. Use a lambda-based filter
 * to retain employees whose salary is at least the threshold. Print
 * names in input order.
 *
 * Input:
 * N; employee name/salary records; threshold
 *
 * Expected Output:
 * Qualifying employee names or None
 *
 * Test Case 1:
 * Input:
 * 3
 * Ravi 30000
 * Anu 45000
 * Sam 25000
 * 30000
 * Output: Ravi Anu
 *
 * Test Case 2:
 * Input:
 * 2
 * A 10000
 * B 15000
 * 20000
 * Output: None
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

class LambdaEmployee {
    private final String name;
    private final double salary;

    LambdaEmployee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class FilterEmployeesWithLambda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        List<LambdaEmployee> employees = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            employees.add(new LambdaEmployee(sc.next(), sc.nextDouble()));
        }
        double threshold = sc.nextDouble();
        employees.removeIf(employee -> employee.getSalary() < threshold);

        if (employees.isEmpty()) {
            System.out.println("None");
        } else {
            System.out.println(employees.stream().map(LambdaEmployee::getName)
                    .collect(Collectors.joining(" ")));
        }
        sc.close();
    }
}
