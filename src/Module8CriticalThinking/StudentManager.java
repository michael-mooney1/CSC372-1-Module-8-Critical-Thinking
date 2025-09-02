package Module8CriticalThinking;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Scanner;

class Student {
    private String name;
    private String address;
    private double gpa;

    public Student(String name, String address, double gpa) {
        this.name = name;
        this.address = address;
        this.gpa = gpa;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Address: " + address + ", GPA: " + gpa;
    }
}

public class StudentManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Student> students = new LinkedList<>();

        while (true) {
            System.out.print("Enter student name (or 'done' to finish): ");
            String name = scanner.nextLine().trim();
            if (name.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Enter address: ");
            String address = scanner.nextLine().trim();

            double gpa = -1;
            while (true) {
                System.out.print("Enter GPA (0.0 - 4.0): ");
                String gpaInput = scanner.nextLine().trim();
                try {
                    gpa = Double.parseDouble(gpaInput);
                    if (gpa >= 0.0 && gpa <= 4.0) {
                        break;
                    } else {
                        System.out.println("Invalid GPA! Must be between 0.0 and 4.0.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter a numeric GPA.");
                }
            }

            students.add(new Student(name, address, gpa));
        }

        // Sort by name (ascending)
        Collections.sort(students, Comparator.comparing(Student::getName));

        // Write to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"))) {
            for (Student s : students) {
                writer.write(s.toString());
                writer.newLine();
            }
            System.out.println("Student data saved to students.txt");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        scanner.close();
    }
}
