package strategy;

interface PaymentStrategy {
    void pay(Double amount);
}

class CashPayment implements PaymentStrategy {
    @Override
    public void pay(Double amount) {
        System.out.println("Paid " + amount + " using cash.");
    }
}

class CardPayment implements PaymentStrategy {
    @Override
    public void pay(Double amount) {
        System.out.println("Paid " + amount + " using credit card.");
    }
}


// The context: This code demonstrates the Strategy design pattern for payment processing.
// Different payment methods (cash, card) implement the PaymentStrategy interface.
// The main method shows how to use these strategies interchangeably at runtime.

class ShoppingCart {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void checkout(double amount) {
        strategy.pay(amount);
    }
}

public class Strategy {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.setStrategy(new CardPayment());
        cart.checkout(1000);

        cart.setStrategy(new CashPayment());
        cart.checkout(5000);
    }
}