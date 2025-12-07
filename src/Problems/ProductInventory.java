/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Problems;

import java.util.ArrayList;
import java.util.Collections;

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public String toString() {
        return "Name: " + name + ", Price: " + price + ", Quantity: " + quantity;
    }
}

public class ProductInventory {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 50000, 5));
        products.add(new Product("Mouse", 500, 20));
        products.add(new Product("Keyboard", 1500, 10));

        System.out.println("All Products:");
        for (Product p : products) {
            System.out.println(p);
        }

        products.removeIf(p -> p.getName().equals("Mouse"));
        System.out.println("\nAfter removing Mouse:");
        for (Product p : products) {
            System.out.println(p);
        }
        
        double totalValue = 0;
        for (Product p : products) {
            totalValue += p.getPrice() * p.getQuantity();
        }
        System.out.println("\nTotal Inventory Value: " + totalValue);

        Collections.sort(products, (a, b) -> Double.compare(a.getPrice(), b.getPrice()));
        System.out.println("\nProducts sorted by Price (Low to High):");
        for (Product p : products) {
            System.out.println(p);
        }
    }
}

