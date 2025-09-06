import with.strategy.design.pattern.OrderService;
import with.strategy.design.pattern.strategy.UpiPayment;
import without.strategy.design.pattern.OrderServiceWithoutStrategyDesignPattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        OrderService orderService = new OrderService(new UpiPayment());
        orderService.checkout(1000);

        OrderServiceWithoutStrategyDesignPattern orderServiceWithoutStrategyDesignPattern
                = new OrderServiceWithoutStrategyDesignPattern();
        orderServiceWithoutStrategyDesignPattern.checkout(1000, "CreditCard");

        /*
        * If we need to add a new payment method, using the strategy design pattern, we can simply
        * implement the PaymentStrategy in the new class without touching the other code.
        * */
    }
}