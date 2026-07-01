package com.prachi.lld.solid.isp.violation;

public class Waiter implements RestaurantEmployee{

    @Override
    public void takeOrder() {
        System.out.println("Waiter is taking order");
    }

    @Override
    public void serveFood() {
        System.out.println("Waiter is serving food");
    }

    @Override
    public void cookFood() {
        // Waiter does not cook food, but has to implement this method due to the fat interface
        throw new AssertionError("Waiter cannot cook food");
    }

    @Override
    public void cleanKitchen() {
        // Waiter does not clean kitchen, but has to implement this method due to the fat interface
        throw new AssertionError("Waiter cannot clean kitchen");
    }
}
