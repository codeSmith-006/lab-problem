// Base class Shape
class Shape {
    // Method to be overridden by subclasses
    public void show() {
        System.out.println("This is a Shape.");
    }

    // Method that will NOT be overridden
    public void getInfo() {
        System.out.println("This method belongs to the class: Shape");
    }
}

// Subclass Circle that inherits Shape
class Circle extends Shape {
    // Overriding the show() method
    @Override
    public void show() {
        System.out.println("This is a Circle.");
    }
    // getInfo() is inherited directly from Shape (not overridden)
}

// Subclass Rectangle that inherits Shape
class Rectangle extends Shape {
    // Overriding the show() method
    @Override
    public void show() {
        System.out.println("This is a Rectangle.");
    }
    // getInfo() is inherited directly from Shape (not overridden)
}

// Main class
public class PolymorphismDemo {
    public static void main(String[] args) {

        // Creating parent and child class objects
        Shape shape = new Shape(); // Base class object
        Shape circle = new Circle(); // Polymorphic reference
        Shape rectangle = new Rectangle();// Polymorphic reference

        // Demonstrating method overriding (Runtime Polymorphism)
        System.out.println("=== Demonstrating show() method (Overridden) ===");
        shape.show(); // Calls Shape's show()
        circle.show(); // Calls Circle's show()
        rectangle.show(); // Calls Rectangle's show()

        // Demonstrating inherited method (Not overridden)
        System.out.println("\n=== Demonstrating getInfo() method (Inherited) ===");
        shape.getInfo(); // From Shape
        circle.getInfo(); // From Shape (inherited, not overridden)
        rectangle.getInfo(); // From Shape (inherited, not overridden)
    }
}
