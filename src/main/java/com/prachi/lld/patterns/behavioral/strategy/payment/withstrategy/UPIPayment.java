package com.prachi.lld.patterns.behavioral.strategy.payment.withstrategy;

public class UPIPayment implements PaymentTypes{
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void processPayment(double amt) {
        System.out.println("Processing UPI payment of amount: "
                + amt + " for UPI ID: " + upiId);
    }
}
