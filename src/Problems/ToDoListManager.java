/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Problems;

import java.util.ArrayList;
import java.util.Collections;

class Task {
    String description;
    int priority; // 1 = High, 2 = Medium, 3 = Low

    // Constructor
    Task(String description, int priority) {
        this.description = description;
        this.priority = priority;
    }

    public String getDescription() { return description; }
    public int getPriority() { return priority; }

    public void setPriority(int priority) { this.priority = priority; }

    public String toString() {
        return "Task: " + description + ", Priority: " + priority;
    }
}

public class ToDoListManager {
    public static void main(String[] args) {
        ArrayList<Task> tasks = new ArrayList<>();

        tasks.add(new Task("Finish homework", 1));
        tasks.add(new Task("Buy groceries", 3));
        tasks.add(new Task("Call friend", 2));

        System.out.println("All Tasks:");
        for (Task t : tasks) {
            System.out.println(t);
        }

        for (Task t : tasks) {
            if (t.getDescription().equals("Buy groceries")) {
                t.setPriority(1);
            }
        }
        System.out.println("\nAfter updating priority:");
        for (Task t : tasks) {
            System.out.println(t);
        }

        Collections.sort(tasks, (a, b) -> Integer.compare(a.getPriority(), b.getPriority()));
        System.out.println("\nTasks sorted by Priority (High to Low):");
        for (Task t : tasks) {
            System.out.println(t);
        }

        Collections.sort(tasks, (a, b) -> a.getDescription().compareTo(b.getDescription()));
        System.out.println("\nTasks sorted alphabetically:");
        for (Task t : tasks) {
            System.out.println(t);
        }
    }
}

