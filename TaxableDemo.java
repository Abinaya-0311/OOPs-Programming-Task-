// Q2: Taxable Interface Program

import java.util.Scanner;

// Taxable Interface
interface Taxable {
    double salesTax = 0.07;     // 7%
    double incomeTax = 0.105;   // 10.5%

    double calcTax();           // Abstract method
}

// Employee class implementing Taxable
class Employee implements Taxable {
    private int empId;
    private String name;
    private double salary;

    public Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public double calcTax() {
        return salary * incomeTax;
    }

    public void display() {
        System.out.println("Employee ID: " + empId + " | Name: " + name + " | Salary: " + salary + " | Income Tax: " + calcTax());
    }
}

// Product class implementing Taxable
class Product implements Taxable {
    private int pid;
    private double price;
    private int quantity;

    public Product(int pid, double price, int quantity) {
        this.pid = pid;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public double calcTax() {
        return price * salesTax;
    }

    public void display() {
        System.out.println("Product ID: " + pid + " | Price: " + price + " | Quantity: " + quantity + " | Sales Tax: " + calcTax());
    }
}

// Main class
public class TaxableDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Employee details
        System.out.println("Enter Employee Details:");
        System.out.print("Emp ID: ");
        int empId = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        Employee emp = new Employee(empId, name, salary);

        // Product details
        System.out.println("\nEnter Product Details:");
        System.out.print("Product ID: ");
        int pid = sc.nextInt();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        System.out.print("Quantity: ");
        int qty = sc.nextInt();
        Product prod = new Product(pid, price, qty);

        System.out.println("\n--- Tax Calculation Results ---");
        emp.display();
        prod.display();

        sc.close();
    }
}
