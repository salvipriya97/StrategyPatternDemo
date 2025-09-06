package without.strategy.design.pattern;

public class OrderServiceWithoutStrategyDesignPattern {
    public void checkout(double amount, String paymentStrategy) {
        if (paymentStrategy.equals("CreditCard")) {
            System.out.println("Paying " + amount + " using credit card..");
        } else if (paymentStrategy.equals("UPI")) {
            System.out.println("Paying " + amount + " using UPI..");
        } else if (paymentStrategy.equals("DebitCard")) {
            System.out.println("Paying " + amount + " using debit card..");
        } else {
            throw new UnsupportedOperationException("Invalid payment option");
        }
    }

    /*
    * Here this class does not follow the Open-closed design principle
    * To support a new payment option we will need to update the order strategy class
    * There will be a lot of if else statements and a difficult to maintain code base
    * */
}
