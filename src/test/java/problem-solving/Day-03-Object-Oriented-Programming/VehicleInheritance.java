package practice.problem_solving.day_03_object_oriented_programming;
/*
 * Q3. Vehicle Inheritance – Easy
 *
 * Problem:
 * Create a Vehicle class with brand and speed, and a Car subclass with
 * fuelType. Use super to initialize inherited fields. Read the values
 * and display all details.
 *
 * Input:
 * Brand, speed, fuel type
 *
 * Expected Output:
 * Vehicle and car details
 *
 * Test Case 1:
 * Input:
 * Toyota 120 Petrol
 *
 * Output:
 * Brand: Toyota
 * Speed: 120
 * Fuel: Petrol
 *
 * Test Case 2:
 * Input:
 * Tata 80 Electric
 *
 * Output:
 * Brand: Tata
 * Speed: 80
 * Fuel: Electric
 */

import java.util.Scanner;

class Vehicle {
    protected final String brand;
    protected final int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
}

class Car extends Vehicle {
    private final String fuelType;

    Car(String brand, int speed, String fuelType) {
        super(brand, speed);
        this.fuelType = fuelType;
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Fuel: " + fuelType);
    }
}

public class VehicleInheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String brand = sc.next();
        int speed = sc.nextInt();
        String fuelType = sc.next();
        Car car = new Car(brand, speed, fuelType);
        car.displayDetails();
        sc.close();
    }
}
