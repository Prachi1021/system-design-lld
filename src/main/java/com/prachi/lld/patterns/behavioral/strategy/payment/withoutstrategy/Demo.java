package com.prachi.lld.patterns.behavioral.strategy.payment.withoutstrategy;

public class Demo {
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment("CREDIT_CARD", 100.0);
        paymentProcessor.processPayment("PAYPAL", 200.0);
        paymentProcessor.processPayment("BITCOIN", 300.0);
    }
}
