package com.prachi.lld.solid.isp.solution;

public class Demo {

    public static void main(String[] args) {
        Chef chef = new Chef();
        chef.cookFood();
        chef.cleanKitchen();
        chef.prepareIngredients();

        Waiter waiter = new Waiter();
        waiter.takeOrder();
        waiter.serveFood();
    }
}
