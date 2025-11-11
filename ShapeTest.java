// Write a Java program to create a base class Shape with methods draw() and ¢
// two subclasses Circle and Cylinder. Override the draw() method in
// respective shape. In addition, override the calculateArea() method in
// calculate and return the total surface area of the cylinder.

import java.util.Scanner;

/*
 * ================================
 * Base Class: Shape
 * -------------------------------
 * Demonstrates:
 * - Inheritance (superclass)
 * - Abstraction (base methods to be overridden)
 * - Polymorphism (methods behave differently in subclasses)
 * ================================
 */
class Shape {
    // Base method to "draw" a shape
    public void draw() {
        System.out.println("Drawing a generic shape...");
    }

    // Base method to calculate area (to be overridden)
    public double calculateArea() {
        System.out.println("Calculating area of a generic shape...");
        return 0;
    }
}

/*
 * ================================
 * Subclass: Circle
 * -------------------------------
 * Inherits from Shape and overrides methods
 * Demonstrates:
 * - Method overriding (draw(), calculateArea())
 * - Encapsulation (private radius)
 * ================================
 */
class Circle extends Shape {
    private double radius;

    // Constructor to initialize radius
    public Circle(double radius) {
        this.radius = radius;
    }

    // Override draw() to draw a circle
    @Override
    public void draw() {
        System.out.println("Drawing a Circle...");
    }

    // Override calculateArea() to compute area of circle
    @Override
    public double calculateArea() {
        double area = Math.PI * radius * radius;
        return area;
    }
}

/*
 * ================================
 * Subclass: Cylinder
 * -------------------------------
 * Inherits from Shape and overrides methods
 * Demonstrates:
 * - Inheritance (extends Shape)
 * - Method Overriding
 * - Using superclass (Shape) polymorphically
 * ================================
 */
class Cylinder extends Shape {
    private double radius;
    private double height;

    // Constructor to initialize radius and height
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    // Override draw() to draw a cylinder
    @Override
    public void draw() {
        System.out.println("Drawing a Cylinder...");
    }

    // Override calculateArea() to calculate total surface area of the cylinder
    @Override
    public double calculateArea() {
        // Formula: 2πr(h + r)
        double surfaceArea = 2 * Math.PI * radius * (height + radius);
        return surfaceArea;
    }
}

/*
 * ================================
 * Main Class: ShapeTest
 * -------------------------------
 * Demonstrates:
 * - Polymorphism (using Shape reference to call subclass methods)
 * - Dynamic Method Dispatch
 * - User input
 * ================================
 */
public class ShapeTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input for Circle
        System.out.print("Enter radius of Circle: ");
        double r = sc.nextDouble();

        // Create Circle object
        Shape circle = new Circle(r);
        circle.draw();
        System.out.println("Area of Circle = " + circle.calculateArea());

        System.out.println("--------------------------------");

        // Input for Cylinder
        System.out.print("Enter radius of Cylinder: ");
        double rc = sc.nextDouble();
        System.out.print("Enter height of Cylinder: ");
        double h = sc.nextDouble();

        // Create Cylinder object
        Shape cylinder = new Cylinder(rc, h);
        cylinder.draw();
        System.out.println("Total Surface Area of Cylinder = " + cylinder.calculateArea());

        sc.close();
    }
}
