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
