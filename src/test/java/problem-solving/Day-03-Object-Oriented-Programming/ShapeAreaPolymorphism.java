package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q2. Shape Area Using Runtime Polymorphism – Moderate
 *
 * Problem:
 * Create an abstract Shape class with an abstract area() method.
 * Implement Circle and Rectangle. Read a shape type and dimensions,
 * store the object in a Shape reference, and print its area to two
 * decimals. Use pi = 3.14.
 *
 * Input:
 * C radius, or R length width
 *
 * Expected Output:
 * Area
 *
 * Test Case 1:
 * Input:
 * C 3
 *
 * Output:
 * 28.26
 *
 * Test Case 2:
 * Input:
 * R 4 5
 *
 * Output:
 * 20.00
 */

import java.util.Locale;
import java.util.Scanner;

abstract class Shape {
    public abstract double area();
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    private final double length;
    private final double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double area() {
        return length * width;
    }
}

public class ShapeAreaPolymorphism {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        Shape shape;
        if (type.equals("C")) {
            shape = new Circle(sc.nextDouble());
        } else {
            shape = new Rectangle(sc.nextDouble(), sc.nextDouble());
        }
        System.out.printf(Locale.US, "%.2f%n", shape.area());
        sc.close();
    }
}
