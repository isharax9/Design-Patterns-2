package decorator;

/**
 * This class demonstrates the Decorator Design Pattern using a simple example.
 * The Decorator pattern allows behavior to be added to individual objects, either statically or dynamically,
 * without affecting the behavior of other objects from the same class.
 */

interface Coffee{
    double cost();
    String description();
}

class SimpleCoffee implements Coffee {
    @Override
    public double cost() {
        return 2.0; // Base cost of simple coffee
    }

    @Override
    public String description() {
        return "Simple Coffee";
    }
}


public class Decorator {
    // 1. Decorator Base Class
    /**
     * The CoffeeDecorator class is an abstract class that implements the Coffee interface.
     * It serves as a base for all concrete decorators, allowing them to add additional functionality
     * while still adhering to the Coffee interface.
     */
    abstract static class CoffeeDecorator implements Coffee {
        protected Coffee coffee;

        public CoffeeDecorator(Coffee coffee) {
            this.coffee = coffee;
        }

        @Override
        public double cost() {
            return coffee.cost();
        }

        @Override
        public String description() {
            return coffee.description();
        }
    }

    // 2. Concrete Decorators
    /**
     * MilkDecorator adds milk to the coffee and modifies its cost and description.
     */
    static class MilkDecorator extends CoffeeDecorator {
        public MilkDecorator(Coffee coffee) {super(coffee);}

        @Override
        public double cost() {
            return super.cost() + 0.5; // Adds cost of milk
        }

        @Override
        public String description() {
            return super.description() + ", Milk"; // Adds milk to the description
        }
    }

    /**
     * SugarDecorator adds sugar to the coffee and modifies its cost and description.
     */
    static class SugarDecorator extends CoffeeDecorator {
        public SugarDecorator(Coffee coffee) {
            super(coffee);
        }

        @Override
        public double cost() {
            return super.cost() + 0.2; // Adds cost of sugar
        }

        @Override
        public String description() {
            return super.description() + ", Sugar"; // Adds sugar to the description
        }
    }

    /**
     * Main method to demonstrate the Decorator pattern.
     */
    public static void main(String[] args) {
        Coffee myCoffee = new SimpleCoffee();
        System.out.println(myCoffee.description() + " costs $" + myCoffee.cost());

        myCoffee = new MilkDecorator(myCoffee);
        System.out.println(myCoffee.description() + " costs $" + myCoffee.cost());

        myCoffee = new SugarDecorator(myCoffee);
        System.out.println(myCoffee.description() + " costs $" + myCoffee.cost());
    }
}
