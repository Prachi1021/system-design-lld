package com.prachi.lld.patterns.behavioral.strategy.payment.withstrategy;

// Context class - holds reference to a strategy object
public class ShoppingCart {
    private PaymentTypes paymentStrategy;

    public ShoppingCart(PaymentTypes paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout(double amount) {
        paymentStrategy.processPayment(amount);
    }
}
