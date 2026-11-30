package practice.problem_solving.day_08_java_io;
/*
 * Q8. Serialize and Deserialize Student – Tough
 *
 * Problem:
 * Create a Serializable Student class with roll number, name and
 * marks. Serialize it to a file, deserialize it and print the
 * recovered details. Use serialVersionUID and handle I/O and class
 * loading errors.
 *
 * Input:
 * File path; roll number, name, marks
 *
 * Expected Output:
 * Recovered student details or Serialization Error
 *
 * Test Case 1:
 * Input: student.dat 101 Ravi 88.5
 * Output: 101 Ravi 88.5
 *
 * Test Case 2:
 * Input: invalid-path/student.dat 101 Anu 90
 * Output: Serialization Error
 */

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Scanner;

class SerializableStudent implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int rollNumber;
    private final String name;
    private final double marks;

    SerializableStudent(int rollNumber, String name, double marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
    }

    public String toDisplayString() {
        return rollNumber + " " + name + " " + marks;
    }
}

public class SerializeAndDeserializeStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.next();
        SerializableStudent student = new SerializableStudent(
                sc.nextInt(), sc.next(), sc.nextDouble());
        try {
            try (ObjectOutputStream output = new ObjectOutputStream(
                    new FileOutputStream(path))) {
                output.writeObject(student);
            }
            try (ObjectInputStream input = new ObjectInputStream(
                    new FileInputStream(path))) {
                SerializableStudent recovered = (SerializableStudent) input.readObject();
                System.out.println(recovered.toDisplayString());
            }
        } catch (IOException | ClassNotFoundException exception) {
            System.out.println("Serialization Error");
        }
        sc.close();
    }
}
