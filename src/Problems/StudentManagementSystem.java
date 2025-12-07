/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Student {
    int id;
    String name;
    double grade;

    Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student by ID");
            System.out.println("3. Remove Student by ID");
            System.out.println("4. Display Students");
            System.out.println("5. Sort by Name");
            System.out.println("6. Sort by Grade (Descending)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Grade: ");
                    double grade = sc.nextDouble();
                    students.add(new Student(id, name, grade));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;
                    for (Student s : students) {
                        if (s.getId() == searchId) {
                            System.out.println("Student Found: " + s);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Student not found!");
                    break;

                case 3:
                    System.out.print("Enter ID to remove: ");
                    int removeId = sc.nextInt();
                    boolean removed = students.removeIf(s -> s.getId() == removeId);
                    if (removed) System.out.println("Student removed successfully!");
                    else System.out.println("Student not found!");
                    break;

                case 4:
                    System.out.println("\nAll Students:");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 5:
                    Collections.sort(students, (a, b) -> a.getName().compareTo(b.getName()));
                    System.out.println("Students sorted by Name:");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 6:
                    Collections.sort(students, (a, b) -> Double.compare(b.getGrade(), a.getGrade()));
                    System.out.println("Students sorted by Grade Descending:");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
