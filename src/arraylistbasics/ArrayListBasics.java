/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arraylistbasics;

import java.util.ArrayList;

public class ArrayListBasics {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        System.out.println("Initial List: " + numbers);

        int element = numbers.get(1);
        System.out.println("Element at index 1: " + element);

        numbers.set(1, 25);
        System.out.println("After set operation: " + numbers);
        
        numbers.remove(0);
        System.out.println("After remove operation: " + numbers);

        boolean has30 = numbers.contains(30);
        System.out.println("Contains 30? " + has30);

        System.out.println("Final List: " + numbers);
    }
}

