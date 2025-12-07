/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.ArrayList;
import java.util.Collections;

class Student {
    int id;
    String name;
    double grade;

    Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public String getName() { return name; }
    public double getGrade() { return grade; }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
    }
}

public class StudentSorting {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "Leah", 90));
        students.add(new Student(102, "Shaira", 88));
        students.add(new Student(103, "Whenz", 95));

        Collections.sort(students, (a, b) -> Double.compare(b.getGrade(), a.getGrade()));
        System.out.println("Sorted by Grade Descending:");
        for (Student s : students) {
            System.out.println(s);
        }

        Collections.sort(students, (a, b) -> a.getName().compareTo(b.getName()));
        System.out.println("\nSorted by Name Alphabetically:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
