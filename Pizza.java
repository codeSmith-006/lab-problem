// Pizza that stores information about a single pizza. It should contain the
// a. Private instance variables to store the size of the pizza (either small, medium,
// or large), the number of cheese toppings, the number of pepperoni toppings,
// i and the number of ham toppings
// b. Constructor(s) that set all of the instance variables.
// c. Public methods to get and set the instance variables.
// d. A public method named calcCost( ) that returns a double that is the cost of the
// pizza.
// e. Public method named getDescription( ) that returns a String containing the
// : pizza size, quantity of each topping.
// cost is determined by:
// : $10 + $2 per topping
// ‘Medium: $12 + $2 per topping
// Large: $14 + $2 per topping
// Write test code to create several pizzas and output their descriptions. For example, a large
// pizza with one cheese, one pepperoni and two ham toppings should cost a total of $22.
// Now Create a PizzaOrder class that allows up to three pizzas to be saved in an order. Each
// } pizza saved should be a Pizza object. Create a method calcTotal() that returns the cost of
// order. In the runner, order two pizzas and return the total cost.


/*
 * ==============================================
 * Class: Pizza
 * Demonstrates:
 *  - Encapsulation (private variables)
 *  - Constructors
 *  - Getter/Setter methods
 *  - Cost calculation based on size and toppings
 * ==============================================
 */
public class Pizza {
    // Private instance variables
    private String size; // small, medium, large
    private int cheeseToppings;
    private int pepperoniToppings;
    private int hamToppings;

    // Constructor
    public Pizza(String size, int cheeseToppings, int pepperoniToppings, int hamToppings) {
        this.size = size.toLowerCase();
        this.cheeseToppings = cheeseToppings;
        this.pepperoniToppings = pepperoniToppings;
        this.hamToppings = hamToppings;
    }

    // Getters and Setters
    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size.toLowerCase();
    }

    public int getCheeseToppings() {
        return cheeseToppings;
    }

    public void setCheeseToppings(int cheeseToppings) {
        this.cheeseToppings = cheeseToppings;
    }

    public int getPepperoniToppings() {
        return pepperoniToppings;
    }

    public void setPepperoniToppings(int pepperoniToppings) {
        this.pepperoniToppings = pepperoniToppings;
    }

    public int getHamToppings() {
        return hamToppings;
    }

    public void setHamToppings(int hamToppings) {
        this.hamToppings = hamToppings;
    }

    // Method to calculate cost
    public double calcCost() {
        int totalToppings = cheeseToppings + pepperoniToppings + hamToppings;
        double baseCost = 0;

        switch (size) {
            case "small":
                baseCost = 10;
                break;
            case "medium":
                baseCost = 12;
                break;
            case "large":
                baseCost = 14;
                break;
            default:
                System.out.println("Invalid size. Defaulting to small.");
                baseCost = 10;
        }

        return baseCost + (2 * totalToppings);
    }

    // Method to return pizza description
    public String getDescription() {
        return "Pizza size: " + size.toUpperCase() +
               "\nCheese toppings: " + cheeseToppings +
               "\nPepperoni toppings: " + pepperoniToppings +
               "\nHam toppings: " + hamToppings +
               "\nTotal cost: $" + calcCost();
    }
}
