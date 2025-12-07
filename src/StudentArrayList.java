/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.ArrayList;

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

public class StudentArrayList {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "Leah", 90));
        students.add(new Student(102, "Shaira", 85));
        students.add(new Student(103, "Whenz", 95));

        System.out.println("All Students:");
        for (Student s : students) {
            System.out.println(s);
        }

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getName().equals("Shaira")) {
                students.get(i).setGrade(88); // Update grade
            }
        }

        System.out.println("\nAfter updating Ben's grade:");
        for (Student s : students) {
            System.out.println(s);
        }

        students.removeIf(s -> s.getName().equals("Caryd"));

        System.out.println("\nAfter removing Caryd:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}

