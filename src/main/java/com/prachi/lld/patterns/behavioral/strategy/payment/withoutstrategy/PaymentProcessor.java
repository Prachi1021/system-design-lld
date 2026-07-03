package com.prachi.lld.patterns.behavioral.strategy.payment.withoutstrategy;

public class PaymentProcessor {
    public void processPayment(String type, double amt){
        switch (type) {
            case "CREDIT_CARD":
                System.out.println("Processing credit card payment of amount: " + amt);
                break;
            case "PAYPAL":
                System.out.println("Processing PayPal payment of amount: " + amt);
                break;
            case "BITCOIN":
                System.out.println("Processing Bitcoin payment of amount: " + amt);
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + type);

            //Adding another payment method(crypto) requires modifying this class
            // This keeps growing with each new payment method
            // bad design
        }
    }
}
