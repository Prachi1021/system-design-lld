package com.prachi.lld.patterns.behavioral.strategy.payment.withstrategy;

public class Demo {
    public static void main(String[] args){
        ShoppingCart cart1 = new ShoppingCart(new CreditCardPayment("1234-5678-9012-3456"));
        cart1.checkout(100.0);
    }
}
