package com.prachi.lld.patterns.behavioral.strategy.payment.withstrategy;

public class CreditCardPayment implements PaymentTypes{

    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment(double amt) {
        System.out.println("Processing credit card payment of amount: "
                + amt + " for card number: " + cardNumber);
    }
}
