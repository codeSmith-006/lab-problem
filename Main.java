// We have to calculate the area of a rectangle, a square and a circle, Create an abstract class
// ‘Shape’ with three abstract methods namely 'RectangleArea’ taking two parameters,
// 'SquareArea' and 'CircleArea’ taking one parameter cach, The parameters of 'RectangleArea’
// are its length and breadth, that of SquareArea' is its side and that of ‘CireloArea’ is its radins,
// Now create another class Ares containing all the three methods ‘RectangloArea’, 'SquareAres’
// and 'CircleArea’ for printing the area of rectangle, square and eirolo respectively, Create an
// object of class ‘Area’ and call all the three methods, Repeat the process for 4 reotanglos, 4
// squares and 5 circles, a,

// Abstract class Shape
abstract class Shape {
    abstract void RectangleArea(double length, double breadth);

    abstract void SquareArea(double side);

    abstract void CircleArea(double radius);
}

// Class Area that extends Shape and implements all abstract methods
class Area extends Shape {

    // Method to calculate area of a rectangle
    @Override
    void RectangleArea(double length, double breadth) {
        double area = length * breadth;
        System.out.println("Area of Rectangle (" + length + " x " + breadth + ") = " + area);
    }

    // Method to calculate area of a square
    @Override
    void SquareArea(double side) {
        double area = side * side;
        System.out.println("Area of Square (side " + side + ") = " + area);
    }

    // Method to calculate area of a circle
    @Override
    void CircleArea(double radius) {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle (radius " + radius + ") = " + area);
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {
        Area a = new Area();

        System.out.println("---- RECTANGLES ----");
        a.RectangleArea(4, 5);
        a.RectangleArea(6, 8);
        a.RectangleArea(10, 12);
        a.RectangleArea(7.5, 3.2);

        System.out.println("\n---- SQUARES ----");
        a.SquareArea(4);
        a.SquareArea(6);
        a.SquareArea(8);
        a.SquareArea(10);

        System.out.println("\n---- CIRCLES ----");
        a.CircleArea(3);
        a.CircleArea(4.5);
        a.CircleArea(6);
        a.CircleArea(8);
        a.CircleArea(10);
    }
}
