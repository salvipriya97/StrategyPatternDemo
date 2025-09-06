package with.strategy.design.pattern;

import with.strategy.design.pattern.strategy.PaymentStrategy;

public class OrderService {
    PaymentStrategy paymentStrategy;

    public OrderService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(double amount) {
        paymentStrategy.pay(amount);
    }
}
